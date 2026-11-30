class Solution {
    public int countValidStrings(int n, int k) {
        int mod = 1000000007;
        long ans = 1;
        for (int i = 0; i < n; i++) {
            if (i < k) {
                ans = (ans * 26) % mod;
            } else {
                ans = (ans * 25) % mod;
            }
        }
        return (int) ans;
    }
}