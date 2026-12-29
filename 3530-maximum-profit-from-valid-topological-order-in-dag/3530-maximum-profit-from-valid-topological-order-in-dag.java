
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        // Store prerequisite nodes using bitmasks
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        // -1 means this state is not reachable
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        // Process every possible mask
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            // Try selecting the next node
            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                // Already processed
                if ((mask & bit) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((mask & prerequisites[i]) == prerequisites[i]) {

                    int newMask = mask | bit;

                    int newProfit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        newProfit
                    );
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
