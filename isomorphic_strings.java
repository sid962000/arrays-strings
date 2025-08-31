class Solution {
    public boolean isIsomorphic(String s, String t) {
        /*Map<Character,Integer> m1 = new HashMap<>();
        Map<Character,Integer> m2 = new HashMap<>();

        for(int i=0;i<s.length();i++){
            if(m1.containsKey(s.charAt(i))){
                int freq = m1.get(s.charAt(i));
                m1.put(s.charAt(i),freq+1);
            }
            m1.put(s.charAt(i),1);
        }

        for(int i=0;i<t.length();i++){
            if(m2.containsKey(t.charAt(i))){
                int freq = m2.get(t.charAt(i));
                m2.put(t.charAt(i),freq+1);
            }
            m2.put(t.charAt(i),1);
        }

        // map size should be same + (freq of every char of m1 = freq of every char of m2)

        if (m1.size() != m2.size()) return false;

        List<Integer> freq1 = new ArrayList<>(m1.values());
        List<Integer> freq2 = new ArrayList<>(m2.values());

        Collections.sort(freq1);
        Collections.sort(freq2);

        return freq1.equals(freq2);*/

    //freq check is not enough -> we need to track exact character-to-character mappings
    //above logic failing on this TC -> s = "bbbaaaba" , t = "aaabbbba" 

    if (s.length() != t.length()) return false;

    Map<Character, Character> mapST = new HashMap<>();
    Map<Character, Character> mapTS = new HashMap<>();

    for (int i = 0; i < s.length(); i++) {
        char c1 = s.charAt(i);
        char c2 = t.charAt(i);

        if (mapST.containsKey(c1)) {
            if (mapST.get(c1) != c2) return false;
        } else {
            mapST.put(c1, c2);
        }

        if (mapTS.containsKey(c2)) {
            if (mapTS.get(c2) != c1) return false;
        } else {
            mapTS.put(c2, c1);
        }
    }

    return true;
    }
}