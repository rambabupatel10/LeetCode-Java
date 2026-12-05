class Solution {
    public int maximum69Number(int num) {
        int temp = num;
        int place = 1;
        int pos = 0;

        while (temp > 0) {
            int digit = temp % 10;

            if (digit == 6) {
                pos = place;
            }

            place *= 10;
            temp /= 10;
        }

        return num + 3 * pos;
    }
}