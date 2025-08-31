//moore-voting algo

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int count1 = 0;
        int count2 = 0;
        int maj1 = nums[0];
        int maj2 = nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==maj1){
                count1++;
            }
            else if(nums[i]==maj2){
                count2++;
            }
            else if(count1==0){
                maj1 = nums[i];
                count1=1;
            }else if(count2==0){
                maj2=nums[i];
                count2=1;
            }else{
                count1--;
                count2--;
            }
        }

        //verification
        int freq1 =0;
        int freq2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==maj1){
                freq1++;
            }
            else if(nums[i]==maj2){
                freq2++;
            }
        }

        if(freq1>Math.floor(nums.length/3)){
            ans.add(maj1);
        }
        if(freq2>Math.floor(nums.length/3)){
            ans.add(maj2);
        }
        return ans;
    }
}