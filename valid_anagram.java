//An anagram is a word or phrase formed by rearranging the letters of another word or phrase, using all the original letters exactly once
class Solution {
    public boolean isAnagram(String s, String t) {
            if (s.length() != t.length()) return false;
    
    char[] a = s.toCharArray();
    char[] b = t.toCharArray();
    Arrays.sort(a);
    Arrays.sort(b);
    
    return Arrays.equals(a, b);
    }
}