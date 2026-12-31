class Solution {
    public int maximumDifference(int[] nums) {
       int n=nums.length;
       boolean flag=true;
        for(int i=0;i<n-1;i++){
            if(nums[i]<nums[i+1]){
               flag=false;
            }
        }
        int put=Integer.MIN_VALUE;
        int max=Integer.MIN_VALUE;
        int[] pref=new int[n];
        pref[n-1]=nums[n-1];
        if(flag){
            return -1;
        }
        else{
        for(int i=n-2;i>=0;i--){
            put=Math.max(pref[i+1],nums[i]);
            pref[i]=put;
        }
        for(int i=0;i<n;i++){
           int  ans=pref[i]-nums[i];
            max=Math.max(ans,max);
        }
        }
        return max;

    }
}