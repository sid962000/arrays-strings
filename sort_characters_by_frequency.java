class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[125];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)]++;
        }

        List<Character> chars = new ArrayList<>();
        for (int i = 0; i < 125; i++) {
            if (freq[i] > 0) {
                chars.add((char) i);
            }
        }

        //ensure characters with higher frequencies appear first in the list.
        Collections.sort(chars, (a, b) -> freq[b] - freq[a]);

        StringBuilder res = new StringBuilder();
        for (char ch : chars) {
            for (int i = 0; i < freq[ch]; i++) {
                res.append(ch);
            }
        }

        return res.toString();

    }
}