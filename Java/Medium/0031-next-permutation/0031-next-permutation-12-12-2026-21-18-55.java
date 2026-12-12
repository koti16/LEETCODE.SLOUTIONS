class Solution {
    public void nextPermutation(int[] nums) {
        //step-1: Find the pivot element
        int i = nums.length-2;

        while(i >= 0 && nums[i]>=nums[i+1]){
            i--;
        }

        //step-2: find the next greater element
        if(i >=0){
            int j = nums.length-1;

            while(nums[j]<=nums[i]){
                j--;
            }
            //step-3:swap pivat and next greater element
            int temp =  nums[i];
            nums[i] = nums[j];
            nums[j] = temp;

        }
        //step 4: reverse the suffix
        int left = i+1;
        int right = nums.length-1;
        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }


    }
}