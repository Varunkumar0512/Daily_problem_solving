class Solution {
    public String reverseWords(String s) {
       char [] str=s.toCharArray();
       int s1=0;
       for(int i=0;i<=str.length;i++){
        if(i==str.length||str[i]==' '){
            for(int j=i-1;s1<j;s1++,j--){
                char tem=str[s1];
                str[s1]=str[j];
                str[j]=tem;
            }
            s1=i+1;
        }

       } 
       return new String(str);
    }
}