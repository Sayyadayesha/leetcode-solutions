
class Solution {
    public long maxProduct(int[] nums) {

        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;

        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;

        long abs1 = Long.MIN_VALUE;
        long abs2 = Long.MIN_VALUE;

        for (int num : nums) {
            long x = num;
            long abs = Math.abs(x);

            // Two largest absolute values
            if (abs >= abs1) {
                abs2 = abs1;
                abs1 = abs;
            } else if (abs > abs2) {
                abs2 = abs;
            }

            // Three largest values
            if (x >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x >= max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }

            // Two smallest values
            if (x <= min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }

        // Case 1: Replaced element is included
        long ans = 100000L * abs1 * abs2;

        // Case 2: Replaced element is not included
        // This is possible only when n >= 4
        if (nums.length >= 4) {
            long p1 = max1 * max2 * max3;
            long p2 = min1 * min2 * max1;

            ans = Math.max(ans, Math.max(p1, p2));
        }

        return ans;
    }
}
