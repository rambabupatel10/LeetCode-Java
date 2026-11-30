class Solution {
    public int reverseDigit(int n) {
        int reverse = 0;
        while (n > 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }
        return reverse;
    }
    public int findMirrorException(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int reverse = reverseDigit(nums[i]);
            boolean found = false;
            for (int j = 0; j < nums.length; j++) {
                if (reverse == nums[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return nums[i];
            }
        }
        return -1;
    }
}