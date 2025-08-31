// User function Template for Java
//sumA−a[i]+b[j]=sumB−b[j]+a[i]
//a[i]−b[j]=(sumA−sumB)/2
//target = diff/2
// this implies diff should always be even 
// 2 pointer approach

class Solution {
    boolean findSwapValues(int[] a, int[] b) {
         Arrays.sort(a); //1 1 1 2 2 4 = 11
         Arrays.sort(b); //3 3 3 6 = 15
         int sum1 =0;
         for(int i=0;i<a.length;i++){
             sum1+=a[i];
         }
         int sum2=0;
         for(int i=0;i<b.length;i++){
             sum2+=b[i];
         }
         int diff=sum1-sum2;
         if(diff%2!=0){
             return false;
         }
         int target = diff/2;
         
         int i=0;
         int j=0;
         while(i<a.length && j<b.length){
            int currentDiff = a[i] - b[j];
            if (currentDiff == target) {
                return true;  // Found the pair
            } else if (currentDiff < target) {
                i++;  // Need bigger a[i]
            } else {
                j++;  // Need bigger b[j]
            }
         }
         return false;
    }
}
