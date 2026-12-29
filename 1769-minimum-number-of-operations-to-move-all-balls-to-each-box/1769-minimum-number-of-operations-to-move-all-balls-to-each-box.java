class Solution {
    public int[] minOperations(String boxes) {
        int [] arr = new int [boxes.length()];
        int n=boxes.length();
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=0;j<n;j++){
                if(boxes.charAt(j)=='1'){
                    c+=Math.abs(i-j);
                }
            arr[i]=c;
            }
        }
        return arr;
    }
}