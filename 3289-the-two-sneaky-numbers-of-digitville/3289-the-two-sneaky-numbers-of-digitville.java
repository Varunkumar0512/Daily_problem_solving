class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n=nums.length;
        int [] arr = new int [2];
        int k=0;
        boolean [] vis= new boolean[nums.length];
       for(int i=0;i<n;i++){
        int count=0;
        if(vis[i]){
            continue;
        }
        for(int j=0;j<n;j++){
            if(nums[i]==nums[j]&&i!=j){
                count++;
                vis[j]=true;
            }
        }
        if(count>=1){
            arr[k++]=nums[i];
        }
       }
       return arr;
    }
}