class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int copy=x;
        while(copy>0){
            sum+=copy%10;
            copy=copy/10;
        }
        if(x%sum==0) return sum;
        return -1;
    }
}