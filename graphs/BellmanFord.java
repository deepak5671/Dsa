/*
Problem Statement (Bellman-Ford: single-source shortest path with negative weights)
You are given a directed graph with n vertices (0 to n-1) and a list of weighted edges.
Edge weights can be negative. Find the shortest distance from a source vertex to every
other vertex. If the graph has a negative weight cycle reachable from the source,
report it, because shortest paths are then undefined.

Input: n = 3, edges = [(0,1,5), (1,2,-2), (0,2,10)], src = 0
Output: [0, 5, 3]
Explanation: 0 -> 1 costs 5, then 1 -> 2 costs -2, so vertex 2 is reached at cost 3 (cheaper than the direct edge of 10).
*/

import java.util.*;

class Edge {
    int u, v, w;
    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

public class BellmanFord {

    public static long[] bellmanFord(int n, List<Edge> edges, int src) {
        long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n];
        int[] parent = new int[n];

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        // Relax edges n-1 times
        for (int i = 0; i < n - 1; i++) {
            for (Edge e : edges) {
                if (dist[e.u] != INF && dist[e.u] + e.w < dist[e.v]) {
                    dist[e.v] = dist[e.u] + e.w;
                    parent[e.v] = e.u;
                }
            }
        }

        // Check for negative cycle
        for (Edge e : edges) {
            if (dist[e.u] != INF && dist[e.u] + e.w < dist[e.v]) {
                throw new RuntimeException("Negative weight cycle detected");
            }
        }

        return dist;   // parent[] can be returned too if you want paths
    }

    public static void main(String[] args) {
        List<Edge> edges = Arrays.asList(
            new Edge(0, 1, 5),
            new Edge(1, 2, -2),
            new Edge(0, 2, 10)
        );

        long[] dist = bellmanFord(3, edges, 0);
        System.out.println(Arrays.toString(dist));
    }
}

/*
 Time Complexity
- O(V × E) → Every edge is relaxed V-1 times, plus one more pass to detect a negative cycle.
 Space Complexity
- O(V) → The dist and parent arrays hold one entry per vertex.
*/
