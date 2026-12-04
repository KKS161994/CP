
/**
 * 
## Next DSA Question — Cheapest Flights Within K Stops (LC 787)




You are given `n` cities connected by directed flights. Each flight is represented as:

```
[from, to, price]
```

Given a source city `src`, destination city `dst`, and integer `k`, return the cheapest price to travel from `src` to `dst` using at most `k` intermediate stops.

Return `-1` if no such route exists.

### Example 1

```
n = 4
flights = [
  [0, 1, 100],
  [1, 2, 100],
  [2, 3, 100],
  [0, 3, 500]
]
src = 0
dst = 3
k = 1
```

Output: `500`

The route `0 → 1 → 2 → 3` costs 300 but has two intermediate stops, exceeding `k = 1`.

### Example 2

```
n = 3
flights = [
  [0, 1, 100],
  [1, 2, 100],
  [0, 2, 500]
]
src = 0
dst = 2
k = 1
```

Output: `200`

### Example 3

Same graph, but `k = 0`.

Output: `500`

### Constraints

- `2 ≤ n ≤ 100`
- `0 ≤ flights.length ≤ n(n−1)/2`
- `1 ≤ price ≤ 10,000`
- `0 ≤ k < n`
- No flights from a city to itself.
- No duplicate directed flight pairs.
- `src != dst`.

### Java skeleton

```

import java.util.*;

public class CheapestFlights {

    public int findCheapestPrice(
            int n,
            int[][] flights,
            int src,
            int dst,
            int k) {

        // Your implementation
        return -1;
    }

    public static void main(String[] args) {
        CheapestFlights s = new CheapestFlights();

        System.out.println(s.findCheapestPrice(
            4,
            new int[][] {
                {0,1,100}, {1,2,100},
                {2,3,100}, {0,3,500}
            },
            0, 3, 1
        )); // 500

        System.out.println(s.findCheapestPrice(
            3,
            new int[][] {
                {0,1,100}, {1,2,100}, {0,2,500}
            },
            0, 2, 1
        )); // 200

        System.out.println(s.findCheapestPrice(
            3,
            new int[][] {
                {0,1,100}, {1,2,100}, {0,2,500}
            },
            0, 2, 0
        )); // 500
    }
}

```

Interviewer instruction: Explain your algorithm and state representation before coding. Be particularly precise about how you enforce the stop constraint.

I won't provide hints unless you ask.
 * CheapestFlightWithinKStops
 */

/***
 * Clarification
 * What would we return if no valid path exist

Or from or to doesnt exist in routes

So we need to track number of stops as well price as well

Awesome
 * 1. What if no valid path exists? Return -1.

2. What if src or dst doesn't appear in any flight? Both are guaranteed to be valid city IDs between 0 and n-1. However, they may have no incoming or outgoing flights. If no valid route connects them, return -1.

3. Do we need to account for both price and number of stops? Yes. A valid answer must satisfy both requirements:
- Minimum total price.
- At most k intermediate stops.
One important clarification: a direct flight from src to dst has zero intermediate stops.

You've identified the two constraints that matter. I won't suggest how to represent or process them.
 */

import java.util.*;

public class CheapestFlights {
    class Node {
        int dest, price, count;

        Node(int dest, int price, int count) {
            this.dest = dest;
            this.price = price;
            this.count = count;
        }
    }

    class Destination {
        int dest;
        int price;

        Destination(int dest, int price) {
            this.dest = dest;
            this.price = price;
        }
    }

    public int findCheapestPrice(
            int n,
            int[][] flights,
            int src,
            int dst,
            int K) {

        Map<Integer, Set<Destination>> sourceToDestinationMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            sourceToDestinationMap.put(i, new HashSet<>());
        }
        constructGraph(sourceToDestinationMap, flights);

        if (!sourceToDestinationMap.containsKey(src) || !sourceToDestinationMap.containsKey(dst))
            return -1;

        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);

        Queue<Node> flightsSoFar = new ArrayDeque<>();
        flightsSoFar.add(new Node(src, 0, 0));
        prices[src] = 0;

        int minPrice = Integer.MAX_VALUE;

        while (!flightsSoFar.isEmpty()) {
            Node flight = flightsSoFar.poll();
            int destination = flight.dest;
            int count = flight.count;
            int price = flight.price;
            if (count > K) {
                continue;
            }
            
            // FIFO BFS explores routes in nondecreasing number of flights.
            // A cheaper previously discovered route to the same city
            // uses no more flights, so the current route is dominated.
            if (price > prices[destination]) {
                continue;
            }

            for (Destination neighours : sourceToDestinationMap.get(destination)) {
                int newPrice = price + neighours.price;
                if (dst == neighours.dest) {
                    minPrice = Math.min(minPrice, newPrice);
                    continue;
                }

                if (newPrice < prices[neighours.dest]) {
                    prices[neighours.dest] = newPrice;
                    flightsSoFar.offer(new Node(neighours.dest, newPrice, count + 1));
                }
            }

        }
        // Your implementation
        return minPrice == Integer.MAX_VALUE ? -1 : minPrice;
    }

    private void constructGraph(Map<Integer, Set<Destination>> map, int[][] flights) {
        for (int[] flight : flights) {
            int source = flight[0];
            int destination = flight[1];
            int cost = flight[2];
            map.get(source).add(new Destination(destination, cost));
        }
    }

    public static void main(String[] args) {
        CheapestFlights s = new CheapestFlights();

        System.out.println(s.findCheapestPrice(
                4,
                new int[][] {
                        { 0, 1, 100 }, { 1, 2, 100 },
                        { 2, 3, 100 }, { 0, 3, 500 }
                },
                0, 3, 1)); // 500

        System.out.println(s.findCheapestPrice(
                3,
                new int[][] {
                        { 0, 1, 100 }, { 1, 2, 100 }, { 0, 2, 500 }
                },
                0, 2, 1)); // 200

        System.out.println(s.findCheapestPrice(
                3,
                new int[][] {
                        { 0, 1, 100 }, { 1, 2, 100 }, { 0, 2, 500 }
                },
                0, 2, 0)); // 500

        System.out.println(s.findCheapestPrice(
                4,
                new int[][] {
                        { 0, 1, 5 },
                        { 0, 2, 1 },
                        { 2, 1, 1 },
                        { 1, 3, 1 }
                },
                0, 3, 1));
    }
}
