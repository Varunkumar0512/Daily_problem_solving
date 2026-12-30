class Solution {
    public int[] decompressRLElist(int[] nums) {
        int size=0;
        for(int i=0;i<nums.length;i+=2){
          size+=nums[i];
        }
        int [] arr = new int [size];
        int j=0;
        for(int i=0;i<nums.length;i+=2){
       int  freq=nums[i];
       int  elem=nums[i+1];
       for(int k=0;k<freq;k++){
        arr[j++]=elem;
       }
        }
        return arr;
    }
}