class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;
        for (int i = 0; i < nums.length; i++) {
            long a = Math.abs((long) nums[i]);
            if (a > first) {
                second = first;
                first = a;
            } else if (a > second) {
                second = a;
            }
        }
        return first * second * 100000L;
    }
}