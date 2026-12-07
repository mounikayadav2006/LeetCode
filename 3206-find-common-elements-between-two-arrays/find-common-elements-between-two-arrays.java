class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int count1=0;
        int count2=0;
        HashSet<Integer> set1=new HashSet<>();
        HashSet<Integer> set2=new HashSet<>();
        for(int num:nums1){
            set1.add(num);
        }
        for(int num:nums2){
            set2.add(num);
        }
        int[] res1=new int[set1.size()];
        int[] res2=new int[set2.size()];
        int k=0;
        int m=0;
        for(int num:set1){
            res1[k++]=num;
        }
         for(int num:set2){
            res2[m++]=num;
        }
         
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<res2.length;j++){
                if(nums1[i]==res2[j]){
                    count1++;
                }
            }
        }
          for(int i=0;i<nums2.length;i++){
            for(int j=0;j<res1.length;j++){
                if(nums2[i]==res1[j]){
                    count2++;
                }
            }
        }
        int[] ans=new int[2];
        ans[0]=count1;
        ans[1]=count2;
        return ans;
    }
}