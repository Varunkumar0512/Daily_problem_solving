class Solution {
    public boolean checkGoodInteger(int n) {
        int sum1=0;long sum2=0;
        int copy=n;
        while(copy>0){
            sum1+=copy%10;
            copy=copy/10;
        }
        int copy1=n;
        while(copy1>0){
            sum2+=(long)Math.pow(copy1%10,2);
            copy1=copy1/10;
        }
        return sum2-sum1>=50;
    }
}