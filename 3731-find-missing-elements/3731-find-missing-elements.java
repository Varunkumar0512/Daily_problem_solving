class Solution {
    public List<Integer> findMissingElements(int[] nums) {
       List<Integer> l= new ArrayList<>(1);
       Arrays.sort(nums);
       for(int i=0;i<nums.length-1;i++){
        for(int j=nums[i]+1;j<nums[i+1];j++){
            l.add(j);
        }
       }
       return l;
    }
}