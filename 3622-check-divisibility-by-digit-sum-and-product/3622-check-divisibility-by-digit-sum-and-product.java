class Solution {
    public boolean checkDivisibility(int n) {
        int copy=n;
        int sum=0,mul=1,d=0;
        while(copy>0){
       d=copy%10;
       sum+=d;
       mul*=d;
       copy/=10;
        }
return n%(sum+mul)==0;
    }
}