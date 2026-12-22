/*
Problem Statement (Single-Source Shortest Path, Dijkstra)
You are given:
- A weighted undirected graph with V vertices (numbered 0 to V-1).
- Edges as (u, v, weight), where every weight is non-negative.
- A source vertex src.
Goal:
Find the shortest distance from src to every other vertex.
Unreachable vertices should be reported as Integer.MAX_VALUE.
Note: Dijkstra does not work with negative edge weights. Use Bellman-Ford for those.
 */

import java.util.*;

public class Dijkstra {

    // Returns dist[], where dist[v] is the shortest distance from src to v
    static int[] shortestPaths(int V, List<List<int[]>> adj, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // Min-heap of {vertex, distance}, so the closest unvisited vertex comes out first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0];
            int d = cur[1];

            // Stale entry: a shorter path to u was already processed
            if (d > dist[u]) continue;

            // Relax every edge out of u
            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int V = 5;
        int[][] edges = {
            {0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}, {3, 4, 3}
        };

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }

        int src = 0;
        int[] dist = shortestPaths(V, adj, src);
        System.out.println("Shortest distances from " + src + ": " + Arrays.toString(dist));
        // Expected: [0, 3, 1, 4, 7]
    }
}
/*
 Complexity Analysis
- Time Complexity: O((V + E) log V) with a binary heap (PriorityQueue).
  Each edge can push one entry, and each push or poll costs O(log V).
- Space Complexity: O(V + E) for the adjacency list, the dist[] array and the heap.
*/
