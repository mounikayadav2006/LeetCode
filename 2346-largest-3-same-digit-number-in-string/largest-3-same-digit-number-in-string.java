// class Solution {
//     public String largestGoodInteger(String num) {
//         int fin=Integer.MIN_VALUE;
//         for(int i=1;i<num.length()-1;i++){
//             char ch=num.charAt(i);
//             if(ch==num.charAt(i-1) && ch==num.charAt(i+1)){
//                 int ans=ch-'0';
//                 fin=Math.max(fin,ans);
//             }
//         }
//         StringBuilder sb=new StringBuilder();
//         if(fin!=Integer.MIN_VALUE){
//         String ans=String.valueOf(fin);
//         sb.append(fin);
//         sb.append(fin);
//         sb.append(fin);
//         return sb.toString();
//         }
//         return "";
//     }
// }



class Solution {
    public String largestGoodInteger(String num) {
        char fin = ' ';

        for (int i = 1; i < num.length() - 1; i++) {
            char ch = num.charAt(i);

            if (ch == num.charAt(i - 1) && ch == num.charAt(i + 1)) {
                if (ch > fin) {
                    fin = ch;
                }
            }
        }

        if (fin == ' ') {
            return "";
        }

        return "" + fin + fin + fin;
    }
}