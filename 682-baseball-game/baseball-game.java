class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<operations.length;i++){
            String op=operations[i];
            if(!op.equals("C") && !op.equals("D") && !op.equals("+")){
                int num = Integer.parseInt(op);
                st.push(num);
            }
            else if(op.equals("C")){
                st.pop();
            }
            else if(op.equals("D")){
                int db=2*st.peek();
                st.push(db);
            }
            else if(op.equals("+")){
                int a=st.peek();
                int b=st.get(st.size()-2);
                st.push(a+b);
            }
        }
        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
}