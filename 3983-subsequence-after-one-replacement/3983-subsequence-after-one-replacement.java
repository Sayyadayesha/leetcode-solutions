
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        // prefix[i] = earliest position in t available
        // after matching the first i characters of s.
        int[] prefix = new int[n + 1];
        prefix[0] = 0;

        for (int i = 0; i < n; i++) {
            int j = prefix[i];

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                prefix[i + 1] = m + 1;
            } else {
                prefix[i + 1] = j + 1;
            }
        }

        // suffix[i] = latest position in t where
        // the character s[i] can be matched,
        // while matching the remaining suffix.
        int[] suffix = new int[n + 1];
        suffix[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int j = suffix[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            suffix[i] = j;
        }

        // Try replacing each character of s.
        for (int i = 0; i < n; i++) {
            // Prefix before i and suffix after i
            // must leave at least one position in t
            // for the replaced character.
            if (prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
