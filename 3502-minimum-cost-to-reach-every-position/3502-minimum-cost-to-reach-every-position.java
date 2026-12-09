class Solution {
    public int[] minCosts(int[] cost) {
        int [] arr = new int[101];
        for(int i=1;i<cost.length;i++){
            if(cost[i]>cost[i-1]){
                cost[i]=cost[i-1];
            }
        }
        return cost;
    }
}