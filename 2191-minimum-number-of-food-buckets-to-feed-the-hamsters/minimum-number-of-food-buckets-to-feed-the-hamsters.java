class Solution {
    public int minimumBuckets(String hamsters) {
        int count=0;
         char[] s = hamsters.toCharArray();
        int n = s.length;
        for(int i=0;i<n;i++){
            if(s[i] != 'H'){
                continue;
            }
            if(i>0 && s[i-1]=='B'){
                continue;
            }else if(i+1<n && s[i+1]=='.'){
                s[i+1]='B';
                count++;
            }else if(i>0 && s[i-1]=='.'){
                s[i-1]='B';
                count++;
            }
            else{
                return -1;
            }
        }
        return count;
        
    }
}