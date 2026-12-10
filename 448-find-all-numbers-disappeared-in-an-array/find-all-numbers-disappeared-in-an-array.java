class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        boolean[] seen = new boolean[n + 1];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int num = nums[i];
            seen[num] = true;
        }
        for (int num = 1; num <= n; num++) {
            if (!seen[num]) {
                ans.add(num);
            }
        }
        return ans;
    }
}