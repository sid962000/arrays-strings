//bring all the numbers less than or equal to k together
//sliding window - at every time our window is having bad count = count of elements which are greater than k

class Solution {
    
    int minSwap(int[] arr, int k) {
       int count =0;
       for(int i=0;i<arr.length;i++){
           if(arr[i]<=k){
               count++;
           }
       }
       
       int bad=0;
       int j=0;
       for(int i=0;i<count;i++){
           if(arr[i]>k){
               bad++;
           }
           j++;
       }
       
       int mini = bad;
       int i=0;
       while(j<arr.length){
           if(arr[i]>k){
               bad--;
           }
           if(arr[j]>k){
               bad++;
           }
           i++;
           j++;
           mini=Math.min(mini,bad);
       }
       return mini;
      
    }
}
