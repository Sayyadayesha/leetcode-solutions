
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[] dp = new int[n];
        int[] prev = new int[n];

        int ans = 0;

        // Count normal pyramids
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i == 0 || j == 0 || j == n - 1) {
                        dp[j] = 1;
                    } else {
                        dp[j] = 1 + Math.min(
                            prev[j - 1],
                            Math.min(prev[j], prev[j + 1])
                        );
                    }

                    ans += dp[j] - 1;
                } else {
                    dp[j] = 0;
                }
            }

            int[] temp = prev;
            prev = dp;
            dp = temp;
        }

        // Reset arrays
        dp = new int[n];
        prev = new int[n];

        // Count inverse pyramids
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[j] = 1;
                    } else {
                        dp[j] = 1 + Math.min(
                            prev[j - 1],
                            Math.min(prev[j], prev[j + 1])
                        );
                    }

                    ans += dp[j] - 1;
                } else {
                    dp[j] = 0;
                }
            }

            int[] temp = prev;
            prev = dp;
            dp = temp;
        }

        return ans;
    }
}
