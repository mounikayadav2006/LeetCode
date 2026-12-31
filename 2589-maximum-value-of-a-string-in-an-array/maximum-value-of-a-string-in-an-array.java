class Solution {
    public int maximumValue(String[] strs) {
        HashMap<String,Integer>map=new HashMap<>();
        for(String s:strs){
            boolean flag=true;
            char[] ch=s.toCharArray();
            for(char c:ch){
                if(!Character.isDigit(c)){
                    flag=false;
                }
            }
            if(flag){
                int ans=Integer.parseInt(s);
               map.put(s,ans); 
            }
            else{
                map.put(s,s.length());
            }
        }
        int ans=0;
        for(String s:map.keySet()){
            if(map.get(s)>ans){
                ans=map.get(s);
            }
        }
        return ans;
    }
}