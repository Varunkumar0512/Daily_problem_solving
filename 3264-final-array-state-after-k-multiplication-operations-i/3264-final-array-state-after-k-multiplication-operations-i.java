class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
      int min=0;
       for(int j=0;j<k;j++){ 
         min=Integer.MAX_VALUE;
       for(int i=0;i<nums.length;i++){
        min=Math.min(min,nums[i]);
       } 
       
       for(int m=0;m<nums.length;m++){
        if(min==nums[m]){
            nums[m]=nums[m]*multiplier;
            break;
        }
       }
       }
       return nums;
    }
}