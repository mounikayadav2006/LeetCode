class Solution {
    public List<Integer> findValidElements(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int n=nums.length;
        int[] rgt=new int[n];
        rgt[n-1]=Integer.MIN_VALUE;
        for(int i=n-2;i>=0;i--){
            rgt[i]=Math.max(nums[i+1],rgt[i+1]);  
        }
        int left_max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(nums[i]>left_max || nums[i]>rgt[i]){
                ans.add(nums[i]);

            }
            left_max=Math.max(left_max,nums[i]);
        }
        return ans;
        
    }
}