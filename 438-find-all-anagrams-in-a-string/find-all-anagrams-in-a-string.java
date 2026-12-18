class Solution {
     boolean allZero(int []counter){
        for(int i=0;i<26;i++){
            if(counter[i] != 0){
                return false;
            }
        }
        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
         int n=s.length();
        int k=p.length();
        int []counter=new int [26];
        for(int i=0;i<k;i++){
            counter[p.charAt(i)-'a']++;
        }
        int i=0;
        int j=0;
        List<Integer> list=new ArrayList<>();
        while(j<n){
            counter[s.charAt(j)-'a']--;
            if(j-i+1==k){
                if(allZero(counter)){
                    list.add(i);
                }
                counter[s.charAt(i)-'a']++;
                i++;
            }
            j++;
        }
        return list;
        
    }
}