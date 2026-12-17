
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;
        int[] diff = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int m = n - 1;

        // left[i]: equal difference run ending at i
        int[] left = new int[m];

        // right[i]: equal difference run starting at i
        int[] right = new int[m];

        left[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Case 1: No replacement
        int ans = 1;

        for (int i = 0; i < m; i++) {
            ans = Math.max(ans, left[i] + 1);
        }

        // Case 2: Replace an internal element
        for (int k = 1; k < n - 1; k++) {

            int sum = nums[k + 1] - nums[k - 1];

            // Common difference must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            int d = sum / 2;

            int l = 0;
            int r = 0;

            // Extend towards left
            if (k - 2 >= 0 && diff[k - 2] == d) {
                l = left[k - 2];
            }

            // Extend towards right
            if (k + 1 < m && diff[k + 1] == d) {
                r = right[k + 1];
            }

            ans = Math.max(ans, l + r + 3);
        }

        // Case 3: Replace an endpoint
        int start = 0;

        while (start < m) {

            int end = start;

            while (end + 1 < m &&
                   diff[end] == diff[end + 1]) {
                end++;
            }

            int len = end - start + 1;

            // Replace element before this run
            if (start >= 1) {
                ans = Math.max(ans, len + 2);
            }

            // Replace element after this run
            if (end < m - 1) {
                ans = Math.max(ans, len + 2);
            }

            start = end + 1;
        }

        return Math.min(ans, n);
    }
}
