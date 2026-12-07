class Solution {
    public int minimumBuckets(String hamsters) {
        int count=0;
    char[] chArry=hamsters.toCharArray();
       for(int i=0;i<chArry.length;i++){
        if(chArry[i]=='H'){
            if(i>0 && chArry[i-1]=='B'){
                continue;
            }
            if(i+1<chArry.length && chArry[i+1]=='.'){
                chArry[i+1]='B';
                count++;
            }
            else if(i>0 && chArry[i-1]=='.'){
                chArry[i-1]='B';
                count++;
            }
            else{
                return -1;
            }

        }
       }
       return count;
    }
}