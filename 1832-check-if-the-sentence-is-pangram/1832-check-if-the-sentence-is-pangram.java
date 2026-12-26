class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26) return false;
        char [] ch = sentence.toCharArray();
        Arrays.sort(ch);
        int unq=1;
        for(int i=1;i<ch.length;i++){
            if(ch[i]!=ch[i-1]) unq++;
        }
       
        return unq==26;
    }
}