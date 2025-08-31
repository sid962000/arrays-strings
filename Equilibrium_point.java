class Solution {
    // Function to find equilibrium point in the array.
    public static int findEquilibrium(int arr[]) {
        if(arr.length==1){
            return 0;
        }
        
        int[] lsum = new int[arr.length]; 
        lsum[0]=Integer.MAX_VALUE;     
        int sum=0;
        
        int[] rsum = new int[arr.length];
        rsum[arr.length-1]=Integer.MAX_VALUE;
        int s=0;
        
        for(int i=1;i<arr.length;i++){
           sum += arr[i-1];
           lsum[i] = sum;
        }
        
        for(int i =arr.length-2;i>=0;i--){
            s+=arr[i+1];
            rsum[i]=s;
        }
        
        for(int i=0;i<arr.length;i++){
            if(lsum[i]==rsum[i]){
                return i;
            }
        }
        return -1; 
    }
}