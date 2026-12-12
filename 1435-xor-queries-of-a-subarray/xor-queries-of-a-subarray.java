class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
      int[] xor=new int[arr.length];
      int[] ans=new int[queries.length];
      xor[0]=arr[0];
      for(int i=1;i<arr.length;i++){
        xor[i]=xor[i-1]^arr[i];
        
      }
      int i=0;
      for(int[] query:queries){
        int l=query[0];
        int r=query[1];
        if(l==0){
            ans[i++]=xor[r];
        }
        else{
            ans[i++]=xor[l-1]^xor[r];
        }
      }
      return ans;
    }
}