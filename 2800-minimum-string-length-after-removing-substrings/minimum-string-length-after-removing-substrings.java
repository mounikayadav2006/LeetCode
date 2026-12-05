class Solution {
    public int minLength(String s) {
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                char top=st.peek();
                if(ch=='B'&&top=='A'){
                    st.pop();
                }
                else if(ch=='D'&& top=='C'){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
        }
        return st.size();
        
    }
}