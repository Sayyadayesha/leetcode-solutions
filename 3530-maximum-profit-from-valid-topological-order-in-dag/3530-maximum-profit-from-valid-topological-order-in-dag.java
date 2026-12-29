
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prerequisites = new int[n];

        // Store prerequisites using bitmask
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        long[] dp = new long[totalMasks];

        java.util.Arrays.fill(dp, -1);

        // Initially, no nodes are processed
        dp[0] = 0;

        // Explore all possible states
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Current position (1-based)
            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                // Skip if already processed
                if ((mask & bit) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & prerequisites[node]) != prerequisites[node]) {
                    continue;
                }

                // Add current node
                int newMask = mask | bit;

                long newProfit = dp[mask]
                        + (long) score[node] * position;

                // Update maximum profit
                dp[newMask] = Math.max(dp[newMask], newProfit);
            }
        }

        return (int) dp[totalMasks - 1];
    }
}
