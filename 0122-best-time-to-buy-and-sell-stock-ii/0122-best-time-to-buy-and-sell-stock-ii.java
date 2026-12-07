class Solution {
    public int maxProfit(int[] prices) {
        int minvalue =Integer.MAX_VALUE;
        int maxvalue=0,sum=0;
        for(int i=0;i<prices.length-1;i++){
           int  b=prices[i+1]-prices[i];
            if(b>0){
                sum+=b;
            }
        }
     return sum;
    }
}