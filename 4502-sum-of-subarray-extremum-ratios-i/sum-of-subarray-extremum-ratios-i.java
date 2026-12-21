class Solution {
    public double extremumRatioSum(int[] nums) {
        int n=nums.length;
        double sum=0.0;
        for(int i=0;i<n;i++){
        int mx=Integer.MIN_VALUE;
        int mn=Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
            mx=Math.max(nums[j],mx);
            mn=Math.min(nums[j],mn);
                sum+=(double)mx/mn;
            }
           
        }
        return (sum);
        
    }
}