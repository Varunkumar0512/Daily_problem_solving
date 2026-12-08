class Solution {
    public int differenceOfSum(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        int a=0;
        for(int i=0;i<nums.length;i++){
            int copy=nums[i];
            while(copy>0){
        a+=copy%10;
        copy=copy/10;
            }
        }
        return sum-a;
    }
}