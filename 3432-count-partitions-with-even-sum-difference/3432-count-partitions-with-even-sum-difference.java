class Solution {
    public int countPartitions(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length-1;i++){
            int sum1=0,sum2=0;
            for(int j=0;j<nums.length;j++){
                if(j<=i){
                    sum1+=nums[j];
                }
                else {
                    sum2+=nums[j];
                }
                
            }
            int max = Math.abs(sum1-sum2);
            if(max%2==0){
                count++;
            }
        }
        return count;
    }
}