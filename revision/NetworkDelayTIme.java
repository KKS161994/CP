import java.util.*;
// You are given a directed, weighted graph of n nodes, labeled from 1 to n.

// You are given times[i] = [u, v, w], representing the time required for a signal to 
// travel from node u to node v.

// A signal starts at node k.

// Return the minimum time required for every node to receive the signal. 
// If any node cannot receive it, return -1.

public class NetworkDelayTIme {

    class Node{
        int val,time;
        Node(int val, int time){
            this.val = val;
            this.time = time;
        }
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        // Implement independently
        if(k>n) return -1;
        Map<Integer,Map<Integer,Integer>> graph = new HashMap<>();
        Map<Integer,Integer> distMap = new HashMap<>();
        int index;
        for(index = 1;index<=n;index++){
            graph.putIfAbsent(index, new HashMap<>());
            distMap.put(index, Integer.MAX_VALUE);
        }
        for(int[] comm: times){
            int source = comm[0];
            int dest = comm[1];
            int time = comm[2];
            int earliertime = graph.get(source).getOrDefault(dest,Integer.MAX_VALUE);
            graph.get(source).put(dest,Math.min(earliertime,time)); 
        }
        PriorityQueue<Node> queue = new PriorityQueue<>(
            (Node a, Node b) -> {
                if(a.time == b.time) return Integer.compare(a.val,b.val);
                return Integer.compare(a.time,b.time);
            }
        );
        queue.offer(new Node(k, 0));
        distMap.put(k, 0);
        while(!queue.isEmpty()){
            Node node = queue.poll();
            int current = node.val;
            int resultTime = node.time;
            
            if(resultTime>distMap.get(current)) continue;
            if(graph.get(current).isEmpty()) continue;
            for(Map.Entry<Integer,Integer> entry: graph.get(current).entrySet()){
                int newCurrentNode = entry.getKey();
                int newCurrentTime = entry.getValue()+resultTime;
                if(newCurrentTime<distMap.get(newCurrentNode)){
                    distMap.put(newCurrentNode, newCurrentTime);
                    queue.offer(new Node(newCurrentNode, newCurrentTime));
                }
            }

        }
        int result = -1;

        for(Map.Entry<Integer,Integer> entry : distMap.entrySet()){
            if(entry.getValue() == Integer.MAX_VALUE) return -1;
            result = Math.max(result,entry.getValue());
        }

        return result;
    }

    public static void main(String[] args) {
        NetworkDelayTIme solution = new NetworkDelayTIme();

        System.out.println(solution.networkDelayTime(
            new int[][]{{2,1,1},{2,3,1},{3,4,1}}, 4, 2
        ));
        // Expected: 2

        System.out.println(solution.networkDelayTime(
            new int[][]{{1,2,1}}, 2, 1
        ));
        // Expected: 1

        System.out.println(solution.networkDelayTime(
            new int[][]{{1,2,1}}, 2, 2
        ));
        // Expected: -1

        System.out.println(solution.networkDelayTime(
            new int[][]{}, 1, 1
        ));
        // Expected: 0
    }
}
