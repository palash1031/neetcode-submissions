class Solution {
    public int characterReplacement(String s, int k) {
        int[] buckets = new int[26];
        int i = 0;
        int maxFreq = 0;
        int currmax = 0;

        for (int j = 0; j < s.length(); j++) {
            buckets[s.charAt(j) - 'A']++;
            maxFreq = Math.max(maxFreq, buckets[s.charAt(j) - 'A']);

            while (j - i + 1 - maxFreq > k) {
                buckets[s.charAt(i) - 'A']--;
                i++;
            }
            currmax = Math.max(currmax, j - i + 1);
        }
        return currmax;
    }
}
