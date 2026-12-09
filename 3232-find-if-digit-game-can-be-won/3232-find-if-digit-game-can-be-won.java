class Solution {
    public boolean canAliceWin(int[] nums) {
        int sum1=0,sum2=0;
      for(int i=0;i<nums.length;i++){
        int c=0,a=nums[i];
        while(a>0){
            c++;
            a=a/10;
        }
        if(c==1){
            sum1+=nums[i];
        }
        else {
            sum2+=nums[i];
        }
      
        
      }  
      if(sum1>sum2|| sum2> sum1){
        return true;
      }
      return false;
    }
}