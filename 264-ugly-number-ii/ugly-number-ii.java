class Solution {
    public int countUgly(long mid) {
        int count = 0;

        for (long i = 1; i <= mid; i *= 2) {
            for (long j = i; j <= mid; j *= 3) {
                for (long k = j; k <= mid; k *= 5) {
                    count++;
                }
            }
        }

        return count;
    }
    public int nthUglyNumber(int n) {
        long low = 1;
        long high = Integer.MAX_VALUE;

        while (low < high) {
            long mid = low + (high - low) / 2;

            if (countUgly(mid) < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }
}