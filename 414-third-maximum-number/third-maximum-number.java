// class Solution {
//     public int thirdMax(int[] nums) {
//         int n=nums.length;
//         Arrays.sort(nums);
//         HashSet<Integer>set=new HashSet<>();
//         for(int num:nums){
//             set.add(num);
//         }
//         ArrayList<Integer> lst=new ArrayList<>(set);
//         Collections.sort(lst,Collections.reverseOrder());
//         if(lst.size()<3){
//             return lst.get(0);
//         }
//         return lst.get(2);

   
//     }
// }

class Solution {
    public int thirdMax(int[] nums) {

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for(int n : nums) {

            if(n == first || n == second || n == third) {
                continue;
            }

            if(n > first) {
                third = second;
                second = first;
                first = n;
            }
            else if(n > second) {
                third = second;
                second = n;
            }
            else if(n > third) {
                third = n;
            }
        }

        if(third == Long.MIN_VALUE) {
            return (int)first;
        }

        return (int)third;
    }
}