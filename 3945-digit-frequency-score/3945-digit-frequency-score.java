class Solution {
    public int digitFrequencyScore(int n) {
    int copy =n;
    int sum=0;
    while(copy>0){
sum+=copy%10;
copy=copy/10;

    }
    return sum;
    }
}