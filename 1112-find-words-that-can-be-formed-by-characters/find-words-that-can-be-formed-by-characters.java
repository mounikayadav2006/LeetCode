class Solution {
    public int countCharacters(String[] words, String chars) {
        int len=0;
        for(String word:words){
            boolean flag=true;
            StringBuilder chs = new StringBuilder(chars);
            for(int i=0;i<word.length();i++){
                char ch=word.charAt(i);
                int index=chs.indexOf(String.valueOf(ch));
                if(index==-1){
                    flag=false;
                    break;
                }
                else{
                    chs.deleteCharAt(index);
                }

            }
            if(flag){
                len+=word.length();
            }
        }
        return len;
        
    }
}