class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> triplits = new ArrayList<>();
           

        for (int i = 0; i < nums.length;i++) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i-1]) continue;
            int left = i + 1;
            int right = nums.length -1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum>0) right--;
                else if (sum<0) left++;
                else {
                    List<Integer> triplit = new ArrayList<>(List.of(nums[i],nums[left],nums[right]));
                    triplits.add(triplit);
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left-1]) {
                        left++;
                    }
                }
            }
        } return triplits;
    } 
}
