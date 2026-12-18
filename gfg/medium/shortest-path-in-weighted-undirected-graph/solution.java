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