class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0, mid = 0 , right = nums.length-1;
        while(mid<=right){
            if((nums[mid] %2) == 0) {
                int temp = nums[left];
                nums[left] = nums[mid];
                nums[mid] = temp;
                left++;
                mid++;
                
            }
            else {
                int temp = nums[mid];
                nums[mid] = nums[right];
                nums[right] = temp;
                right--;
            }
        }
        return nums;

    }
}