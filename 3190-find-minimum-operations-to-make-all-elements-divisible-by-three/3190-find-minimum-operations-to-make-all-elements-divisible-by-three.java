class Solution {
    public int minimumOperations(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%3==0)continue;
            else{
                if(i%2==0){
                    nums[i]-=1;
                    sum++;
                }
                else{
                    nums[i]+=2;
                    sum++;
                }
            }
        }
        return sum;
    }
}