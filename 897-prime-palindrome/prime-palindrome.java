class Solution {
    public boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public int primePalindrome(int n) {
        if (n >= 8 && n <= 11) {
            return 11;
        }
        for (int i = 1; ; i++) {
            int palindrome = i;
            int temp = i / 10;

            while (temp > 0) {
                palindrome = palindrome * 10 + temp % 10;
                temp /= 10;
            }
            if (palindrome >= n && isPrime(palindrome)) {
                return palindrome;
            }
        }
    }
}