class Solution {
    public int[] leftRightDifference(int[] nums) {
        int [] left = new int [nums.length];
        int [] right = new int [nums.length];
        int [] ans = new int [nums.length];
        int leftsum=0,rightsum=0;
        left[0]=0;
        for(int i=1;i<nums.length;i++){
           left[i]=nums[i-1]+left[i-1];
        }
        int sum=0;
        for(int i=nums.length-1;i>=0;i--){
            right[i]=sum;
            sum+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            ans[i]=Math.abs(left[i]-right[i]);
        }
        return  ans;
    }
   
}