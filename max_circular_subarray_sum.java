//1) TOTAL SUM
//2) MINIMUM SUM USING KADANES
//3) MAXIMUM SUM USING KADANES
//4) CIRC SUM => TOTAL SUM - MINIMUM SUM  
//5) IMP EG) -> [-1 ,-1 ,-1] 

class Solution {
    public int Kadane(int[] arr){
        int maxi = Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            maxi=Math.max(maxi,sum);
            if(sum<0){
                sum=0;
            }
        }
        return maxi;
    }
    public int KadaneMin(int[] arr){
        int mini = Integer.MAX_VALUE;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            mini=Math.min(mini,sum);
            if(sum>0){
                sum=0;
            }
        }    
        return mini;
    }
    public int maxCircularSum(int arr[]) {
        int tsum =0;
        for(int i=0;i<arr.length;i++){
            tsum+=arr[i];
        }
        int maxsum = Kadane(arr);
        int minsum = KadaneMin(arr);
        int max_circular_sum = tsum - minsum;
        if(maxsum>0){
            return Math.max(maxsum,max_circular_sum);
        }
        return maxsum;
    }
}
