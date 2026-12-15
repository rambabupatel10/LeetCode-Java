class Solution {
    public int findSpecialInteger(int[] arr) {
        int n = arr.length;
        int majority1 = 0, majority2 = 0, majority3 = 0;
        int count1 = 0, count2 = 0, count3 = 0;

        for (int i = 0; i < n; i++) {

            if (count1 > 0 && arr[i] == majority1) {
                count1++;
            } else if (count2 > 0 && arr[i] == majority2) {
                count2++;
            } else if (count3 > 0 && arr[i] == majority3) {
                count3++;
            } else if (count1 == 0) {
                majority1 = arr[i];
                count1 = 1;
            } else if (count2 == 0) {
                majority2 = arr[i];
                count2 = 1;
            } else if (count3 == 0) {
                majority3 = arr[i];
                count3 = 1;
            } else {
                count1--;
                count2--;
                count3--;
            }
        }
        count1 = 0;
        count2 = 0;
        count3 = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == majority1) {
                count1++;
            } else if (arr[i] == majority2) {
                count2++;
            } else if (arr[i] == majority3) {
                count3++;
            }
        }
        if (count1 > n / 4){
            return majority1;
        }
        if (count2 > n / 4){
            return majority2;
        }
        if (count3 > n / 4){
            return majority3;
        }

        return -1;
    }
}