class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        boolean [] vis= new boolean[nums.length];
        int sum=0;
        for(int i=0;i<nums.length;i++){
            if(vis[i]) continue;
            int count=1;
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                    vis[j]=true;
                }
            }
            if(count%k==0){
                sum+=nums[i]*count;
                            }
        }
        return sum;
    }
}