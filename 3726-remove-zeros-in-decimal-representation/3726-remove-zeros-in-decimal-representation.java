class Solution {
    public long removeZeros(long n) {
        long copy=n;
        long m=0;
       while(copy>0){
        if(copy%10!=0){
        m=m*10+(copy%10);}
        copy=copy/10;
       }
       long ans=0;
       while(m>0){
        ans=ans*10+(m%10);
        m=m/10;
       }
       return ans;
    }
}