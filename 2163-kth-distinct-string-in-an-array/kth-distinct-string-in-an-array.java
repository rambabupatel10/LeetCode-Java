class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        int count = 0;
        for (int s = 0; s < arr.length; s++) {
            map.put(arr[s], map.getOrDefault(arr[s], 0) + 1);
        }
        for (int s = 0; s < arr.length; s++) {
            if (map.get(arr[s]) == 1) {
                count++;
                if (count == k) {
                    return arr[s];
                }
            }
        }
        return "";
    }
}