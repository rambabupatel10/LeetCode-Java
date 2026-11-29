class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            int index = val - 1;
            if (nums[index] < 0) {
                ans.add(val);
            } else {
                nums[index] = -nums[index];
            }
        }
        return ans;
    }
}