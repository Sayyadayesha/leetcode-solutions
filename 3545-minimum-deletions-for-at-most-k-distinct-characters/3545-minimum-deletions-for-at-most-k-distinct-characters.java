
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Collect frequencies of present characters
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int distinct = list.size();
        int deletions = 0;

        // Remove characters with smallest frequencies
        for (int i = 0; i < distinct - k; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
