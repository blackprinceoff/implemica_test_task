package com.implemica.tasks;

import java.util.*;

/**
 * Task 2: Find minimum transportation cost between city pairs.
 * Uses Dijkstra's algorithm with a priority queue.
 */
public class Task2ShortestPath {

    private static class Edge {
        int target;
        int cost;
        Edge(int target, int cost) { this.target = target; this.cost = cost; }
    }

    private static class Node implements Comparable<Node> {
        int city;
        int dist;
        Node(int city, int dist) { this.city = city; this.dist = dist; }

        @Override
        public int compareTo(Node o) { return Integer.compare(this.dist, o.dist); }
    }

    /** Dijkstra's algorithm — returns shortest distances from src to all cities. */
    public static int[] dijkstra(List<List<Edge>> adj, int src, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        boolean[] visited = new boolean[n];
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(src, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            if (visited[cur.city]) continue;
            visited[cur.city] = true;

            for (Edge e : adj.get(cur.city)) {
                int newDist = dist[cur.city] + e.cost;
                if (newDist < dist[e.target]) {
                    dist[e.target] = newDist;
                    pq.add(new Node(e.target, newDist));
                }
            }
        }
        return dist;
    }

    /** Skips empty lines and returns next meaningful line. */
    private static String nextNonEmptyLine(Scanner sc) {
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
        }
        return "";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int s = Integer.parseInt(nextNonEmptyLine(sc)); // number of tests

        for (int t = 0; t < s; t++) {
            int n = Integer.parseInt(nextNonEmptyLine(sc)); // number of cities

            Map<String, Integer> nameToIndex = new HashMap<>();
            List<List<Edge>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

            // Read cities and their connections
            for (int i = 0; i < n; i++) {
                String name = nextNonEmptyLine(sc);
                nameToIndex.put(name, i);

                int p = Integer.parseInt(nextNonEmptyLine(sc));
                for (int j = 0; j < p; j++) {
                    String[] parts = nextNonEmptyLine(sc).split("\\s+");
                    int nr = Integer.parseInt(parts[0]) - 1; // 1-based → 0-based
                    int cost = Integer.parseInt(parts[1]);
                    adj.get(i).add(new Edge(nr, cost));
                }
            }

            // Process queries
            int r = Integer.parseInt(nextNonEmptyLine(sc));
            Map<Integer, int[]> cache = new HashMap<>();

            for (int q = 0; q < r; q++) {
                String[] parts = nextNonEmptyLine(sc).split("\\s+");
                int srcIdx = nameToIndex.get(parts[0]);
                int dstIdx = nameToIndex.get(parts[1]);

                int[] dist = cache.computeIfAbsent(srcIdx, k -> dijkstra(adj, k, n));
                sb.append(dist[dstIdx]).append("\n");
            }
        }

        System.out.print(sb);
        sc.close();
    }
}