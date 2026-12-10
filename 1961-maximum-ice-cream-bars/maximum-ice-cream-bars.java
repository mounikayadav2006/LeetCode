class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int ans=0;
        int count=0;
        Arrays.sort(costs);
        for(int cost:costs){
            ans+=cost;
            if(ans>coins){
                break;
            }
          
            count++;

        }
        return count;
    }
}