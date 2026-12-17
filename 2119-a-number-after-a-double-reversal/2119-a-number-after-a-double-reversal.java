class Solution {
    public boolean isSameAfterReversals(int num) {
        int copy=num;
       int  rev=0;
        while(copy>0){
            rev=rev*10+(copy%10);
            copy=copy/10;
        }
       int rev1=0;
        while(rev>0){
      rev1=rev1*10+(rev%10);
      rev=rev/10;
        }
        return num==rev1;
    }
}