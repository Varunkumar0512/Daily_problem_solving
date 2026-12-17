class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            int copy=nums[i];
            int c=0;
            while(copy>0){
            c=copy%10;
            if(c==digit){
                count++;
            }
            copy=copy/10;
            }
        }
        return count;
    }
}