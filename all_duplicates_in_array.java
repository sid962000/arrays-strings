//use the numbers as index so that we can mark duplicate number -> hint
class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            int num = Math.abs(nums[i]);
            int idx = num-1;
            if(nums[idx]<0){
                ans.add(num);
            }else{
                nums[idx]*=-1;
            }
        }
        return ans;
    }
}