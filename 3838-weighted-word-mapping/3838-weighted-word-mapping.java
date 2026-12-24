class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        String rev="";
       int k=0;
        for(int i=0;i<words.length;i++){
            int sum=0;
            for( k=0;k<words[i].length();k++){
               sum+=weights[words[i].charAt(k)-'a'];
            }
            sum=sum%26;
            char ch=(char)('z'-sum);
            rev+=ch;
        }
        return rev;
    }
}