class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        char[] ch = s.toCharArray();
        for(int i=1;i<ch.length;i++){
            if(Math.abs(ch[i-1]-ch[i])>2) return false;
        }
        return true;
    }
}