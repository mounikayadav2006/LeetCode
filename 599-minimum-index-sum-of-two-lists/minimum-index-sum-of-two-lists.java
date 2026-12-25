class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
       List<String>res=new ArrayList<>();
       
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<list1.length;i++){
            for(int j=0;j<list2.length;j++){
            if(list1[i].equals(list2[j])){
               if(i+j<ans){
                res.clear();
                res.add(list1[i]);
                ans=i+j;
               }
              else if(i+j==ans){
                res.add(list1[i]);
               }

            }
            }
        }
        return res.toArray(new String[0]);
        
    }
}


// - res.add() → Add an element.
// - res.clear() → Remove all elements.
// - res.size() → Get the number of elements.
// - res.toArray(new String[0]) → Convert ArrayList to String array.