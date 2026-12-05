class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!st.isEmpty()){
                int diff=Math.abs(st.peek()-ch);
                 if(diff==1 || diff==25){
                    st.pop();
                    continue;
                 }
            }
            st.push(ch);
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString(); 
    }
}