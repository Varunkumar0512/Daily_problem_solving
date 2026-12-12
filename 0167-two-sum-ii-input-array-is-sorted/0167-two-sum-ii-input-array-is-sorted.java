class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n1=0,n2=numbers.length-1;
        for(int i=0;i<numbers.length;i++){
            int add = numbers[n1]+numbers[n2];
            if(add==target){
                return new int []{n1+1,n2+1};
            }
            else if(add>target) n2--;
            else n1++;
        }
        return new int[]{-1,-1};
    }
}