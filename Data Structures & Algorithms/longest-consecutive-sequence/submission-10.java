class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 1) return 1;
        else if (nums.length == 0) return 0;
        Arrays.sort(nums);
        int currentSequence = 1;
        int highestSequence = 1;
        for (int i=0; i< nums.length-1;i++) {
            if (nums[i] + 1 == nums[i+1]) {
                currentSequence += 1;
            }
            else if (nums[i] == nums[i+1]) continue;
            else {
                if (currentSequence > highestSequence) highestSequence = currentSequence;
                currentSequence = 1; 
            }
            if (currentSequence > highestSequence) highestSequence = currentSequence;
        }
        return highestSequence;
    }
}
