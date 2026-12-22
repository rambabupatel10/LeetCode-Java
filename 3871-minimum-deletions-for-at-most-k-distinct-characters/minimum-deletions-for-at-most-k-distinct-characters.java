class Solution {
    public int minDeletion(String s, int k) {
        int count=0;
        int freq[]=new int [26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
       Arrays.sort(freq);
        for(int i=0;i<freq.length-k;i++){
            count+=freq[i];
        }
        return count;

    }
}