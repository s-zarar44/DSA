class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = chars.length();
        int score = 0;

        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            char curr = chars.charAt(i);
            freq[curr-'a'] = limits[i];
        }
        
        for (int i = 0; i < word.length(); i++) {
            char curr = word.charAt(i);
            if (freq[curr-'a'] > 0) {
                freq[curr-'a']--;
                score++;
            }
        }
        return score;
    }
}