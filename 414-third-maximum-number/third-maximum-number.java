class Solution {
    public int thirdMax(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        ArrayList<Integer> lst=new ArrayList<>(set);
        Collections.sort(lst,Collections.reverseOrder());
        if(lst.size()<3){
            return lst.get(0);
        }
        return lst.get(2);

   
    }
}
