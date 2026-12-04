
import java.net.URI;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

interface HtmlParser {
    List<String> getUrls(String url);
}

public class WebCrawler {

    private final BlockingQueue<String> frontier =
            new LinkedBlockingQueue<>();

    private final Set<String> visited =
            ConcurrentHashMap.newKeySet();

    private final AtomicInteger pendingTasks =
            new AtomicInteger(0);

    private final Semaphore permits = new Semaphore(100);

    private ExecutorService executor;
    private String hostname;
    private HtmlParser parser;

    public List<String> crawl(String startUrl, HtmlParser parser)
            throws InterruptedException {

        this.parser = parser;
        this.hostname = URI.create(startUrl).getHost();

        // Register initial work before scheduling it
        visited.add(startUrl);
        pendingTasks.incrementAndGet();
        frontier.offer(startUrl);

        try (ExecutorService workers =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            this.executor = workers;

            Thread scheduler = Thread.ofPlatform()
                    .name("crawler-scheduler")
                    .start(this::schedulerLoop);

            scheduler.join();
        }

        return new ArrayList<>(visited);
    }

    private void schedulerLoop() {

        while (pendingTasks.get() > 0) {

            try {
                // Wait briefly so we can recheck completion
                String url = frontier.poll(
                        100, TimeUnit.MILLISECONDS);

                if (url == null) {
                    continue;
                }

                permits.acquire();

                try {
                    executor.submit(() -> {
                        try {
                            fetchAndDiscover(url);
                        } finally {
                            pendingTasks.decrementAndGet();
                            permits.release();
                        }
                    });
                } catch (RuntimeException e) {
                    permits.release();
                    pendingTasks.decrementAndGet();
                    throw e;
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private void fetchAndDiscover(String url) {

        try {
            List<String> links = parser.getUrls(url);

            for (String next : links) {

                if (!sameHost(next)) {
                    continue;
                }

                if (visited.add(next)) {

                    // Count work before publishing to frontier
                    pendingTasks.incrementAndGet();
                    frontier.offer(next);
                }
            }

        } catch (Exception e) {
            System.err.println(
                    "Failed to fetch: " + url + " " + e);
        }
    }

    private boolean sameHost(String url) {
        try {
            return hostname.equals(URI.create(url).getHost());
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
