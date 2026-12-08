class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] front=new long[n];
        long[] back=new long[n];
        front[0]=nums[0];
        long pre_f=front[0];
        for(int i=1;i<n;i++){
            pre_f+=nums[i];
            front[i]=pre_f/(i+1);
        }
        back[n-1]=nums[n-1];
        long pre_b=nums[n-1];
        for(int i=n-2;i>=0;i--){
            pre_b+=nums[i];
            back[i]=pre_b/(n-i);
        }
        long min=Long.MAX_VALUE;
        int index=-1;
        for(int i=0;i<n;i++){
            long leftAvg=front[i];
            long rgtAvg=0;
            if(i!=n-1){
                rgtAvg=back[i+1];
            }

            long ans=Math.abs(leftAvg-rgtAvg);
            if(ans<min){
                min=ans;
                index=i;
            }
        }
        return index;

    }
}