class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] position = new int[1_000_001];

        for (int i = 0; i < nums.length; i++) {
            position[nums[i]] = i;
        }

        for (int i = 0; i < operations.length; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int index = position[oldValue];
            nums[index] = newValue;
            position[newValue] = index;
        }

        return nums;
    }
}