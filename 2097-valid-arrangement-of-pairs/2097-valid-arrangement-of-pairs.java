
import java.util.*;

class Solution {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    List<Integer> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Build graph and calculate degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // Apply Hierholzer's Algorithm
        dfs(start);

        Collections.reverse(result);

        // Convert nodes into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = result.get(i);
            ans[i][1] = result.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node) {
        List<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(next);
        }

        result.add(node);
    }
}
