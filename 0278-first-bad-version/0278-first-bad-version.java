
/* The isBadVersion API is already defined.
   You do not need to implement it. */

public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1;
        int right = n;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {

                // Mid is bad, search on the left side
                right = mid;

            } else {

                // Mid is good, search on the right side
                left = mid + 1;
            }
        }

        return left;
    }
}
