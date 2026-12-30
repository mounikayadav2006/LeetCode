// class Solution {
//     public String addStrings(String num1, String num2) {
//         int n1=Integer.parseInt(num1);
//         int n2=Integer.parseInt(num2);
//         int ans=n1+n2;
//         String str=String.valueOf(ans);
//         return str;

        
//     }
// }

class Solution {
    public String addStrings(String num1, String num2) {
        int i=num1.length()-1;
        int j=num2.length()-1;
        int carry=0;
        StringBuilder sb=new StringBuilder();
        while(i>=0 || j>=0 || carry!=0){
            int sum=carry;
            if(i>=0){
                int n=num1.charAt(i)-'0';
                sum+=n;
                i--;
            }
            if(j>=0){
                int n=num2.charAt(j)-'0';
                sum+=n;
                j--;
            }
            sb.append(sum%10);
            carry=sum/10;

        }
        return sb.reverse().toString();
    }
}