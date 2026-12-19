
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] suffixCost = new long[n + 1];
        long[] dp = new long[n + 1];

        // Calculate prefix sum of nums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
        }

        // Calculate suffix sum of cost
        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        // Dynamic Programming
        for (int i = n - 1; i >= 0; i--) {

            long sumCost = 0;
            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {

                sumCost += cost[j];

                long currentCost =
                    prefixNums[j + 1] * sumCost
                    + dp[j + 1];

                dp[i] = Math.min(dp[i], currentCost);
            }

            // Add the additional k cost
            dp[i] += (long) k * suffixCost[i];
        }

        return dp[0];
    }
}
