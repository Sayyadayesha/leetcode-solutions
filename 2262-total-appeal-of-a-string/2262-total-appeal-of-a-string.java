
class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] last = new int[26];

        // Initially, no character has appeared
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long current = 0;
        long total = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            // New substrings ending at i
            current += i - last[ch];

            // Update last occurrence
            last[ch] = i;

            // Add appeal of all substrings ending at i
            total += current;
        }

        return total;
    }
}
