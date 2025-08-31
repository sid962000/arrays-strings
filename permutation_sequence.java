//brute force(takes excessive time) - use recursion(n fact time) to generate all permutation and then sort(nlogn) then return permutation at k-1 index 

class Solution {
    public String getPermutation(int n, int k) {
        int fact =1;
        List<Integer> l = new ArrayList<>();
        for(int i=1;i<n;i++){
            fact=fact*i;
            l.add(i);
        }
        l.add(n);
        String ans ="";
        k=k-1;
        while(true){
            ans=ans+l.get(k/fact);
            l.remove(k/fact);
            if(l.size()==0){
                break;
            }
            k=k%fact;
            fact=fact/l.size();
        }
return ans;
    }
}