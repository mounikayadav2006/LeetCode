// class Solution {
//     public boolean[] isArraySpecial(int[] nums, int[][] queries) {
//         int row=queries.length;
//         boolean[] ans=new boolean[row];
//         for(int i=0;i<row;i++){
//             boolean flag=true;
//                 for(int k=queries[i][0];k<queries[i][1];k++){
//                     if((nums[k]%2==0 && nums[k+1]%2==0)||
//                     (nums[k]%2!=0 && nums[k+1]%2!=0)){
//                         flag=false;
//                         break;
//                     }
//                 }
//                 ans[i]=flag;
            
//         }
//         return ans;
//     }
// }


class Solution {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int[] pref=new int[nums.length];
        for(int i=1;i<nums.length;i++){
            pref[i]=pref[i-1];
            if(nums[i]%2==nums[i-1]%2){
                pref[i]++;

            }

        }
        boolean[] ans=new boolean[queries.length];
                for(int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];

            if(pref[r] - pref[l] == 0) {
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
}