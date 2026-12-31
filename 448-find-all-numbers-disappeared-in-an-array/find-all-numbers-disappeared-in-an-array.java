// import java.util.*;

// class Solution {
//     public List<Integer> findDisappearedNumbers(int[] nums) {
//         Arrays.sort(nums);

//         List<Integer> ans = new ArrayList<>();
//         int j = 0;

//         for (int i = 1; i <= nums.length; i++) {
//             while (j < nums.length && nums[j] < i) {
//                 j++;
//             }

//             if (j == nums.length || nums[j] != i) {
//                 ans.add(i);
//             }
//         }

//         return ans;
//     }
// }

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer>ans=new ArrayList<>();
        HashSet<Integer>set=new HashSet<>();
        Arrays.sort(nums);
        for(int num:nums){
            set.add(num);
        }
        int n=nums.length;
        for(int i=1;i<=n;i++){
            if(!set.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}