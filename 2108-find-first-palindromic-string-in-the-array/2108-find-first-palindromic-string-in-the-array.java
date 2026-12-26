class Solution {
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            String ch=words[i];
            String rev="";
            for(int j=words[i].length()-1;j>=0;j--){
                rev+=words[i].charAt(j);
            }
        
        if(rev.equals(ch)){
            return rev;
        }
        }
        return "";
    }
}