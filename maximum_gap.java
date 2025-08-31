class Solution {
    public int maximumGap(int[] nums) {
        if(nums.length<2){
            return 0;
        }
        Arrays.sort(nums);
        int i=0;
        int j=1;
        int maxi = Integer.MIN_VALUE;
        while(j<nums.length){
            int diff = nums[j]-nums[i];
            maxi=Math.max(maxi,diff);
            j++;
            i++;
        }
        return maxi;
    }
}