class Solution {
    public int sumBase(int n, int k) {
        String ch=Integer.toString(n,k);    
        int num=Integer.parseInt(ch);
        int sum=0;
        int copy=num;
        while(copy>0){
            sum+=copy%10;
            copy=copy/10;
        }
        return sum;
    }
}