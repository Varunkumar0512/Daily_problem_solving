class Solution {
    public int majorityElement(int[] nums) {
      int c=0,e=0,n=nums.length;
      for(int i=0;i<n;i++){
        if(c==0){
            c=1;
            e=nums[i];
        }
        else if(nums[i]==e) c++;
        else c--;
      }  
      int c1=0;
      for(int i=0;i<n;i++){
        if(nums[i]==e) c1++;
        
      }
     if(c1>n/2){
        return e;
     }
     return 0;
    }
}