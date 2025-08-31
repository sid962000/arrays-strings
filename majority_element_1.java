//moore-voting algo = consider a candidate as long as we find the same element increase count , if the element we encounter is different then decrease
//the count and if count becomes 0 then we have a new candidate and assume the current element as the majority element as the previous candidate count 
//was 0.
//Verification - we check whether the assumed candidate is the majority element or not

class Solution {
    public int majorityElement(int[] nums) {
        int count=1;
        int ans=nums[0];
        for(int i=1;i<nums.length;i++){
            if(count==0){
                ans=nums[i];
            }
            if(nums[i]==ans){
                count++;
            }else{
                count--;
            }
        }
        return ans;
    }
}