class Solution {
    public String reversePrefix(String word, char ch) {
       int n=word.indexOf(ch);
       if(n==-1) return word;
        String rev="";
        for(int i=n;i>=0;i--){
            rev+=word.charAt(i);
        }
        rev+=word.substring(n+1);
        return rev;
    }
}