
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean downward) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dp = new int[n];
        int ans = 0;

        int start = downward ? m - 1 : 0;
        int end = downward ? -1 : m;
        int step = downward ? -1 : 1;

        for (int i = start; i != end; i += step) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (j > 0 && j < n - 1) {
                        curr[j] = 1 + Math.min(
                            dp[j - 1],
                            Math.min(dp[j], dp[j + 1])
                        );

                        ans += curr[j] - 1;
                    } else {
                        curr[j] = 1;
                    }
                }
            }

            dp = curr;
        }

        return ans;
    }
}
