class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int starting=nums[nums.length-1]*nums[nums.length-2]*nums[nums.length-3];
        int ending=nums[0]*nums[1]*nums[nums.length-1];
        return Math.max(starting ,ending);
    }
}