class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String ans="";
       for(String word :words){
        ans=ans+word;
        if(ans.equals(s)){
            return true;
        }
        if(!s.startsWith(ans)){
            return false;
        }
           
       }
        return false;
    }
}