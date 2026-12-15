class Solution {
    public int[] separateDigits(int[] nums) {
       int []arr =new int [10111];
       int j=0;
    for(int i=0;i<nums.length;i++){
        int copy=nums[i];
        int c=0;
        while(copy>0){
            c++;
            copy=copy/10;
        }
        int div=(int)Math.pow(10,c-1);
        int temp=nums[i];
         while (div > 0) {
                int a = temp / div;
                arr[j++] = a;
                temp = temp % div;
                div = div / 10;
            }
        }

        return java.util.Arrays.copyOf(arr, j);
    
    }
}