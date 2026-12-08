class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long[] front=new long[n];
        long[] back=new long[n];
        int count=0;
        front[0]=(long)nums[0];
        back[n-1]=(long)nums[n-1];
        long pre_f=(long)nums[0];
        long pre_b=(long)nums[n-1];
        for(int i=1;i<n;i++){
            pre_f+=(long)nums[i];
            front[i]=pre_f;
        }
        for(int i=n-2;i>=0;i--){
            pre_b+=(long)nums[i];
            back[i]=pre_b;
        }
        for(int i=0;i<n-1;i++){
            if(front[i]>=back[i+1]){
                count++;
            }
        }
        return count;
    }
}