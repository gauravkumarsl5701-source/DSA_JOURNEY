class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch:s.toCharArray()){
            if(!st.isEmpty()){
                if(Math.abs(st.peek()-ch)==1 || Math.abs(st.peek()-ch)==25){
                st.pop();
                }
                else{
                    st.push(ch);
                }
            }
            else {
                st.push(ch);
            }      
        }
        StringBuilder ans=new StringBuilder();
        for(char c:st){
            ans.append(c);
        }
        return ans.toString();
    }
}