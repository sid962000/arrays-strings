class Solution {
    public int subarraySum(int[] arr) {
        //M1 -> BRUTE FORCE - GIVES TLE
        /*int sum=0;
        for(int i=0;i<arr.length;i++){
            int tempsum =0;
            for(int j=i;j<arr.length;j++){
                tempsum +=arr[j];
                sum+=tempsum;
            }
        }
        return sum;*/
        
        //M2 (ELEMENT CONTRIBUTION TECHNIQUE)->
         int n = arr.length;
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            int contribution = arr[i] * (i + 1) * (n - i);
            totalSum += contribution;
        }

        return totalSum;
        
    }
}
