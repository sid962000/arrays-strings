//nesting depth is only decided by opening brackets
//we are always given a VPS that is a balanced string
class Solution {
    public int maxDepth(String s) {
        int maxdepth = 0;
        int countOfOB = 0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                countOfOB++;
                maxdepth = Math.max(countOfOB,maxdepth);
        }
        else if(s.charAt(i)==')'){
            countOfOB--;
        }
    }
    return maxdepth;
}
}