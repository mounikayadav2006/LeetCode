// class Solution {
//     public int missingNumber(int[] arr) {
        // int sum=0;
        // int n=nums.length;
        // int res=n*(n+1)/2;
        // for(int i=0;i<n;i++){
        //   sum=sum+nums[i];
        // }
        // return res-sum;



//           int n=arr.length;
       
//         int total_sum=(n*(n+1))/2;
//         int sum=0;
//         for(int i=0;i<arr.length;i++){
//             sum+=arr[i];
//         }
//         int missing=total_sum-sum;

//         return missing;

        
//     }
// }


// class Solution {
//     public int missingNumber(int[] arr) {
//         int n=arr.length;
//         int miss=0;
//         Arrays.sort(arr);
      
//         for(int i=0;i<=n;i++){
//             //boolean found=false;
//             for(int j=0;j<=n;j++){
//                 if(arr[j]!=i){
//                // found=true;
//                miss=i;
//                 break;
//             }
//             }
            
//         }
//         return miss;
//     }
// }


// class Solution {
//     public int missingNumber(int[] arr) {
       
//         Arrays.sort(arr);
//         for(int i=0;i<arr.length;i++){
//             if(i!=arr[i]){
//                 return i;

//             }
//         }
//         return arr.length;
//     }
// }



// class Solution {
//     public int missingNumber(int[] nums) {

//         int n = nums.length;

//         for (int i = 0; i <= n; i++) {

//             boolean found = false;

//             for (int j = 0; j < n; j++) {

//                 if (nums[j] == i) {
//                     found = true;
//                     break;
//                 }
//             }

//             if (!found) {
//                 return i;
//             }
//         }

//         return -1;
//     }
// }


class Solution {
    public int missingNumber(int[] nums) {
        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor=xor^i;
            xor=xor^nums[i];
        }
        return xor^nums.length;
    }
}