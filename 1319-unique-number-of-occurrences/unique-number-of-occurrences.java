class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < map.size(); i++) {
            int freq = (int) map.values().toArray()[i];

            if (set.contains(freq)) {
                return false;
            }
            set.add(freq);
        }
        return true;
    }
}