class Solution {
     private int countAtMostK(String s, int k) {
        int left = 0, right = 0, count = 0;
        int[] freq = new int[26];  // Array to count frequencies of characters ('a' to 'z')
        int distinctCount = 0;  // To track the number of distinct characters in the current window

        while (right < s.length()) {
            // Expand the window by including the character at 'right'
            char rightChar = s.charAt(right);
            if (freq[rightChar - 'a'] == 0) {
                distinctCount++;  // New distinct character
            }
            freq[rightChar - 'a']++;

            // Shrink the window if the number of distinct characters exceeds 'k'
            while (distinctCount > k) {
                char leftChar = s.charAt(left);
                freq[leftChar - 'a']--;
                if (freq[leftChar - 'a'] == 0) {
                    distinctCount--;  // One distinct character is removed
                }
                left++;
            }

            // Add all substrings that end at 'right' and have at most 'k' distinct characters
            count += right - left + 1;
            right++;
        }

        return count;
    }
    public int countSubstr(String s, int k) {
         return countAtMostK(s, k) - countAtMostK(s, k - 1);
    }
}