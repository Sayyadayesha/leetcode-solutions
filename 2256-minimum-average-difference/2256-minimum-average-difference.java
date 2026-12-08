
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long totalSum = 0;

        // Calculate sum of the entire array
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            // Update prefix sum
            leftSum += nums[i];

            // Calculate left average
            long leftAvg = leftSum / (i + 1);

            // Calculate right average
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }

            // Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}
