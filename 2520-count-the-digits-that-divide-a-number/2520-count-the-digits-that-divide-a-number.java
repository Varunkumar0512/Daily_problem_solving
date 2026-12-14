class Solution {
    public int countDigits(int num) {
        int copy=num,count=0;
        int c=0;
        while(copy>0){
            c=copy%10;
            if(num%c==0){
                count++;
            }
            copy=copy/10;
        }
        return count;
    }
}