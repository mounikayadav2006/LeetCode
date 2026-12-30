// class Solution {
//     public int countBinarySubstrings(String s) {
//         int n=s.length();
//         int ans=0;
//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                 int zeros=0;
//                 int ones=0;
//                 int groups=1;
//                 for(int k=i;k<=j;k++){
//                     if(s.charAt(k)=='0'){
//                     zeros++;
//                     }
//                     else {
//                     ones++;
//                     }
//                     if(k>i && s.charAt(k-1)!=s.charAt(k)){
//                         groups++;
//                     }
//                 }
//                     if(zeros==ones && groups==2){
//                         ans++;
//                     }
//                 }
//             }
        
//         return ans;
        
//     }
// }

class Solution {
    public int countBinarySubstrings(String s) {

        int prev = 0;
        int curr = 1;
        int ans = 0;

        for(int i = 1; i < s.length(); i++) {

            if(s.charAt(i) == s.charAt(i-1)) {
                curr++;
            }
            else {
                ans += Math.min(prev, curr);

                prev = curr;
                curr = 1;
            }
        }

        ans += Math.min(prev, curr);

        return ans;
    }
}