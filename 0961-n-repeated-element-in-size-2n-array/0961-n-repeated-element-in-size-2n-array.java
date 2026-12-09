class Solution {
    public int repeatedNTimes(int[] nums) {
        int max=0,max1=0;
      for(int i=0;i<nums.length;i++){
        int count=0;
        for(int j=0;j<nums.length;j++){
            if(nums[i]==nums[j]&& i!=j){
                count++;
            }
        }
        if(count>max){
            max1=nums[i];
        }
      }  
      return max1;
    }
}