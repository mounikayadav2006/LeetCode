class Solution {
    public int minFlips(String target) {
        int n=target.length();
        int[] initial=new int[n];
        int flips=0;
        char[] arr=target.toCharArray();
         for(int i=0;i<n;i++){
            int current=arr[i]-'0';
            if(flips%2==1){
                current=1-current;
            }
            if(initial[i]!=current){
                initial[i]=1-current;
                flips++;
            }
            
           
        }
         return flips;
        
    }
}