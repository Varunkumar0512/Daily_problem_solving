class Solution {
    public int[] countBits(int n) {
        int [] arr = new int [n+1];
        for(int i=0;i<=n;i++){
        int copy=i;
        int s=0;
        while(copy>0){
         int c=copy%2;
         if(c==1){
            s++;
         }
         copy=copy/2;
        }
        arr[i]=s;
        }
        return arr;
    }
}