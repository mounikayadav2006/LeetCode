class Solution {
    public int tribonacci(int n) {
        if(n==0){
            return 0;
        }
        else if(n==1  || n==2){
            return 1;
        }
        int fib[]=new int[n+1];
        int ans=0;
        fib[0]=0;
        fib[1]=1;
        fib[2]=1;
        for(int i=3;i<=n;i++){
            fib[i]=fib[i-1]+fib[i-2]+fib[i-3];
            ans=fib[i];
        }
        return ans;
        
    }
}