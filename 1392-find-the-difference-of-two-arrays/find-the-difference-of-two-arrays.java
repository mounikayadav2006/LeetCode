class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> lst1=new ArrayList<>();
        List<Integer> lst2=new ArrayList<>();
        HashSet<Integer>set1=new HashSet<>();
        HashSet<Integer>set2=new HashSet<>();
        for(int i=0;i<nums1.length;i++){
            boolean flag=true;
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                   flag=false;
                }
            }
                if(flag && !set1.contains(nums1[i])){
                      lst1.add(nums1[i]);
                      set1.add(nums1[i]);
                }
                
            }
            for(int i=0;i<nums2.length;i++){
            boolean flag=true;
            for(int j=0;j<nums1.length;j++){
                if(nums2[i]==nums1[j]){
                   flag=false;
                }
            }
                if(flag && !set2.contains(nums2[i])){
                      lst2.add(nums2[i]);
                      set2.add(nums2[i]);
                }
                
            }
            res.add(lst1);
            res.add(lst2);
        
        return res;
        
    }
}