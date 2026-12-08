class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long min = Long.MAX_VALUE;
        long leftSum = 0;
        long rightSum = 0;
        for (int i = 0; i < n; i++) {
           rightSum+=nums[i];
        }
            for (int i = 0;i<n; i++) {
                leftSum += nums[i];
                rightSum-=nums[i];
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;
            if (n - i - 1 != 0) {
                rightAvg = rightSum / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < min) {
                min = diff;
                ans = i;
            }
            }
        return ans;
    }
}