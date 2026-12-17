class Solution {
    public int[] resultArray(int[] nums) {
        int n=nums.length;
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        arr1[0]=nums[0];
        arr2[0]=nums[1];
        int p1=1;
        int p2=1;
        for(int i=2;i<n;i++){
            if(arr1[p1-1]>arr2[p2-1]){
                arr1[p1]=nums[i];
                p1+=1;
            }
            else{
                arr2[p2]=nums[i];
                p2++;
            }
        }
        int[] res=new int[n];
        int k=0;
             

        for (int i = 0; i < p1; i++) {
            res[k++] = arr1[i];
        }

        for (int i = 0; i < p2; i++) {
            res[k++] = arr2[i];
        }
        return res;

    }
}