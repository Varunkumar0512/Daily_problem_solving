class Solution {
    public int gcdOfOddEvenSums(int n) {
       int sum1=0,sum2=0;
       for(int i=1;i<2*n;i++){
        if(i%2!=0){
            sum1+=i;
        }
        else sum2+=i;
       } 
       int gcd=0;
       for(int i=1;i<=sum1||i<=sum2;i++){
        if(sum1%i==0 && sum2%i==0){
            gcd=i;
        }
       }
       return gcd;
    }
}