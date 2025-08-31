class Solution {
    public boolean checkInclusion(String s1, String s2) {
        //M1 -> SORTING
        /*int n=s1.length();
        int m=s2.length();
        //sorting string s1
        char [] c = s1.toCharArray();
        Arrays.sort(c);
        String sorted_s1 = new String(c);
        for(int i=0;i<=m-n;i++){
            String substring = s2.substring(i,n+i);
            char[] d = substring.toCharArray();
            Arrays.sort(d);
            String sort = new String(d);

            if(sort.equals(sorted_s1)){
                return true;
            }
        }
        return false;*/

        //M2 - SLIDING WINDOW ->
        int n = s1.length();
        int[] freq_s1 = new int[26];
        for(int i=0;i<s1.length();i++){
            freq_s1[s1.charAt(i)-'a']++;
        }
        int[] freq_s2 = new int[26];
        int i=0;
        int j=0;
        while(j<s2.length()){
            freq_s2[s2.charAt(j)-'a']++;
            if(j-i+1>n){
                freq_s2[s2.charAt(i)-'a']--;
                i++;
            }
            if(Arrays.equals(freq_s1,freq_s2)){
                return true;
            }
            j++;
        }
        return false;
    }
}