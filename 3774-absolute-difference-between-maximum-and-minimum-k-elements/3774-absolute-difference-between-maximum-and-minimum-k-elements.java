class Solution {
    public int absDifference(int[] nums, int k) {
        int sum1=0,sum2=0;
        Arrays.sort(nums);
        for(int i=0;i<k;i++){
            sum1+=nums[i];
             sum2+=nums[nums.length-i-1];
        }
        return Math.abs(sum2-sum1);
    }
}