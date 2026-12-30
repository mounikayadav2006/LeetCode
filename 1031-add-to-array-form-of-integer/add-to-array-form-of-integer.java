class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        StringBuilder sb=new StringBuilder();
        List<Integer>lst=new ArrayList<>();
        String str="";
        for(int n:num){
            str+=n;
        }
        String next=String.valueOf(k);
        int i=str.length()-1;
        int j=next.length()-1;
        int carry=0;
        while(i>=0 || j>=0 || carry!=0){
            int sum=carry;
            if(i>=0){
                int ns=str.charAt(i)-'0';
                sum+=ns;
                i--;
            }
             if(j>=0){
                int ns=next.charAt(j)-'0';
                sum+=ns;
                j--;
            }
            sb.append(sum%10);
            carry=sum/10;
        }
        String ans=sb.reverse().toString();
        char[] op=ans.toCharArray();
        
        int[] arr=new int[num.length];
        for(char ch:op){
                int a=ch-'0';
                lst.add(a);
        }
        return lst;
    }
}