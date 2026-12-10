class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        for(int i=0;i<sentences.length;i++){
        int n =sentences[i].split(" ").length;
       max=Math.max(max,n);
        }
        return max;
    }
}