class Solution {
    public int dominantIndex(int[] nums) {
        int max=0,n=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
                n=i;
            }
           
        } 
        for(int i=0;i<nums.length;i++){
            if(i != n && (long)nums[i] * 2 > max)return -1;
        }
        return n;
    }
}