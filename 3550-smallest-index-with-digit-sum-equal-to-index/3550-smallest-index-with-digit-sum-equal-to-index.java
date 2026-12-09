class Solution {
    public int smallestIndex(int[] nums) {
        
        for(int i=0;i<nums.length;i++){
            int copy=nums[i];
            int sum=0;
            while(copy>0){
                sum+=copy%10;
                copy=copy/10;
            }
            if(sum==i){
                return sum;
            }
        }
        return -1;
    }
}