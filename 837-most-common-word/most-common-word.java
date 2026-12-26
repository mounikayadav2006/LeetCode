class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        String s=paragraph.toLowerCase();
        String[] words = s.replaceAll("[^a-zA-Z]", " ")
                  .trim().split("\\s+");
        HashMap<String,Integer>map=new HashMap<>();
        for(String word:words){
            map.put(word,map.getOrDefault(word,0)+1);
        }
        HashSet<String>set=new HashSet<>();
        for(String str:banned){
            set.add(str);
        }
        int ans=0;
        String fir="";
        for(String word:map.keySet()){
           if(map.get(word)>ans && !set.contains(word)){
            fir=word;
            ans=map.get(word);

           }
        }
        
        return fir;
    }
}