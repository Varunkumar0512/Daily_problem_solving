class Solution {
    public boolean isArraySpecial(int[] nums) {
        int o=0;
       if(nums.length==1) return true;
       else{
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]%2 != nums[i+1]%2){
                o++;
            }
        }

       }
       return o==nums.length-1;
    }
}