// class Solution {
//     public int maximumValue(String[] strs) {
//         HashMap<String,Integer>map=new HashMap<>();
//         for(String s:strs){
//             boolean flag=true;
//             char[] ch=s.toCharArray();
//             for(char c:ch){
//                 if(!Character.isDigit(c)){
//                     flag=false;
//                 }
//             }
//             if(flag){
//                 int ans=Integer.parseInt(s);
//                map.put(s,ans); 
//             }
//             else{
//                 map.put(s,s.length());
//             }
//         }
//         int ans=0;
//         for(String s:map.keySet()){
//             if(map.get(s)>ans){
//                 ans=map.get(s);
//             }
//         }
//         return ans;
//     }
// }


class Solution {
    public int maximumValue(String[] strs) {
        int max = 0;

        for (String s : strs) {
            boolean flag = true;

            for (char c : s.toCharArray()) {
                if (!Character.isDigit(c)) {
                    flag = false;
                    break;
                }
            }

            int val;

            if (flag) {
                val = Integer.parseInt(s);
            } else {
                val = s.length();
            }

            max = Math.max(max, val);
        }

        return max;
    }
}