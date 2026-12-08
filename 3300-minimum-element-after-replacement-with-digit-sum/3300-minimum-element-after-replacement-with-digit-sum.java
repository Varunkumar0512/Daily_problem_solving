class Solution {
    public int minElement(int[] nums) {
       int min=Integer.MAX_VALUE;
        int [] arr = new int [nums.length];
        for(int i=0;i<nums.length;i++){
           int  sum=0;
            int copy =nums[i];
            while(copy>0){
               
            sum+=copy%10;
            copy=copy/10;
            }
            min = Math.min(min,sum);
        }
         return min;
    }
}