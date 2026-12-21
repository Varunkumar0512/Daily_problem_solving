class Solution {
    public int findLucky(int[] arr) {
        int count=0,max=-1;
        boolean [] vis= new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            count=1;
            if(vis[i]) continue;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    vis[j]=true;
                }
            }
            if(count==arr[i]){
                max=Math.max(max,count);
            }
        }
        return max;
    }
}