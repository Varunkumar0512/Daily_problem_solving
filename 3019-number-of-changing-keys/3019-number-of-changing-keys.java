class Solution {
    public int countKeyChanges(String s) {
       String rev= s.toLowerCase();
       int count=0;
        for(int i=0;i<rev.length()-1;i++){
            int j=i+1;
            if(rev.charAt(i)!=rev.charAt(j)) count++;
        }
        return count;
    }
}