//4 3 2 1 7 6 5
//5 6 7 1 2 3 4 = ans

class Solution {
    public void reverse(int[] nums,int sp,int ep){
        int i=sp;
        int j=ep;
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    public void rotate(int[] nums, int k) {
        //This line ensures that the number of rotation steps k doesn’t exceed the size of the array.
        k=k%nums.length;
        reverse(nums,0,nums.length-k-1);
        reverse(nums,nums.length-k,nums.length-1);
        reverse(nums,0,nums.length-1);
    }
}