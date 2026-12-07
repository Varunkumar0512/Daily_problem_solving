class Solution {
    public int minMoves(int[] nums) {
        int maxvalue=0;
        for(int i=0;i<nums.length;i++){
            maxvalue=Math.max(maxvalue,nums[i]);
        }
        int sum=0;
       for(int i=0;i<nums.length;i++){
        sum+=maxvalue-nums[i];
       }
        return sum;
    }
}