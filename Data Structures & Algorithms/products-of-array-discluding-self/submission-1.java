class Solution {
    public int[] productExceptSelf(int[] nums) {
        if (nums.length <= 1) return new int[0];
        int[] output = new int[nums.length];
        int suffix =1;
        output[0] = 1;
        for (int i = 1; i <= nums.length -1;i++) {
            output[i] = output[i-1] * nums[i-1];
        }

        for (int i = nums.length-1; i >=0; i--) {
            output[i] *= suffix;
            suffix *= nums[i];
        }
        return output;
    }
}  
