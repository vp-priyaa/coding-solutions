# Shortest Path from Source to Destination

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected weighted graph with **V** vertices numbered from **1** to **V**, represented by an adjacency list **adj[][][]**, where adj[u] contains pairs [v, w] representing an undirected edge between vertices **u** and **v** with weight **w**.

You are also given two vertices **src** and **dest**. Find the shortest path from src to dest.

- If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is lexicographically smallest.
- If no path exists between src and dest, return {-1}.

 **Note:** The graph contains only positive-weighted edges, and the adjacency list follows 1-based indexing.

 **Examples:** 

```
Input: adj[][][] = [[[2, 2], [4, 1]], [[1, 2], [5, 5], [3, 4]], [[2, 4], [4, 3], [5, 1]], [[1, 1], [3, 3]], [[2, 5], [3, 1]]], src = 1, dest = 5
Output: [1, 4, 3, 5]
Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.

``` ```
Input: adj[][][] = [[[2, 1], [3, 1]], [[1, 1], [4, 1], [5, 2]], [[1, 1], [4, 1]], [[2, 1], [3, 1], [6, 1]], [[2, 2], [6, 1]], [[4, 1], [5, 1]]], src = 1, dest = 6
Output: [1, 2, 4, 6]
Explanation: There are two shortest paths from 1 to 6 with total weight 3: 1 -> 2 -> 4 -> 6 and 1 -> 3 -> 4 -> 6. 
Since [1, 2, 4, 6] is lexicographically smaller, it is returned.

``` ```
Input: adj[][][] = [[[2, 4]], [[1, 4], [3, 2]], [[2, 2]], [[5, 1]], [[4, 1]]], src = 1, dest = 5
Output: [-1]
Explanation: Since there is no path between vertices 1 and 5, so return [-1].

```

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T09:54:03.526Z  

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,int src, int dest) {

        int V = adj.size();

        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        dist[dest] = 0;
        pq.add(new long[]{0, dest});

        // Dijkstra's Algorithm
        while (!pq.isEmpty()) {

            long[] temp = pq.poll();

            long d = temp[0];
            int node = (int) temp[1];

            if (d != dist[node]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(node - 1)) {

                int next = edge.get(0);
                int weight = edge.get(1);

                if (dist[node] + weight < dist[next]) {

                    dist[next] = dist[node] + weight;

                    pq.add(new long[]{dist[next], next});
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        if (dist[src] == Long.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }

        // Reconstruct lexicographically smallest path
        int current = src;
        ans.add(current);

        while (current != dest) {

            int smallest = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(current - 1)) {

                int next = edge.get(0);
                int weight = edge.get(1);

                if (dist[current] == weight + dist[next]) {

                    if (next < smallest) {
                        smallest = next;
                    }
                }
            }

            current = smallest;
            ans.add(current);
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1)