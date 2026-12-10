class Solution {
    public int maximumCount(int[] nums) {
        int e=0,o=0;
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                e++;
            }
            else if (nums[i]<0){
                o++;
            }
      
        }
        max=Math.max(e,o);
        return max;
    }
}