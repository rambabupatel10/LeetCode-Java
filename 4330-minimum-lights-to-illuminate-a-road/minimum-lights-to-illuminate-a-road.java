class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = (int) Math.min(n - 1L, i + (long) lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int active = 0;
        int count = 0;
        int coveredUntil = -1;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0 && i > coveredUntil) {
                count++;
                coveredUntil = Math.min(n - 1, i + 2);
            }
        }
        return count;
    }
}
