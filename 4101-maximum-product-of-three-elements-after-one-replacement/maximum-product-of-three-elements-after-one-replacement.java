class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long a = 100000L * nums[nums.length - 1] * nums[nums.length - 2];
        long b = 100000L * nums[0] * nums[1];
        long c = -100000L * nums[0] * nums[nums.length - 1];
        return Math.max(a, Math.max(b, c));
    }
}