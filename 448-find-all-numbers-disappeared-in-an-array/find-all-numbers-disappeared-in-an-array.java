class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        Arrays.sort(nums);
        int i=0;
        for(int j=1;j<=nums.length;j++){
             if (i == nums.length || nums[i] != j) {
                ans.add(j);
                continue;
            }
            while (i < nums.length && nums[i] == j) {
                i++;
            }
        }
        return ans;
    }
}