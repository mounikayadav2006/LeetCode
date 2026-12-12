// class Solution {
//     public List<Integer> goodIndices(int[] nums, int k) {
//         int n=nums.length;
//         List<Integer> lst=new ArrayList<>();
//         for(int i=k;i<n-k;i++){
//             boolean flag=true;
//           for(int j=1;j<k;j++){
//             if((nums[i-j]>=nums[i-j-1]) || (nums[i+j]>=nums[i+j+1])){
//                 flag=false;
//                 break;
//             }
//           }
//           if(flag){
//             lst.add(i);
//           }
//         }
//         return lst;
// import java.util.*;

// class Solution {
//     public List<Integer> goodIndices(int[] nums, int k) {
//         int n = nums.length;
//         List<Integer> lst = new ArrayList<>();

//         for (int i = k; i < n - k; i++) {
//             boolean flag = true;

//             // Check left side: non-increasing
//             for (int j = i - k + 1; j <= i - 1; j++) {
//                 if (nums[j] > nums[j - 1]) {
//                     flag = false;
//                     break;
//                 }
//             }

//             // Check right side: non-decreasing
//             if (flag) {
//                 for (int j = i + 1; j < i + k; j++) {
//                     if (nums[j] > nums[j + 1]) {
//                         flag = false;
//                         break;
//                     }
//                 }
//             }

//             if (flag) {
//                 lst.add(i);
//             }
//         }

//         return lst;
//     }
// }

//PRECOMPUTATTION
import java.util.*;

class Solution {
    public List<Integer> goodIndices(int[] nums, int k) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Non-increasing sequence ending at i
        for (int i = 1; i < n; i++) {
            if (nums[i] <= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Non-decreasing sequence starting at i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = k; i < n - k; i++) {
            if (left[i - 1] >= k && right[i + 1] >= k) {
                ans.add(i);
            }
        }

        return ans;
    }
}