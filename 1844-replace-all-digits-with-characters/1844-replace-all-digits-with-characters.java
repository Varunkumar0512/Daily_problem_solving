class Solution {
    public String replaceDigits(String s) {
        String rev="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                int num=s.charAt(i)-'0';
                char c =(char)(s.charAt(i-1)+num);
                rev+=String.valueOf(c);
                
            }
            else
            {
                rev+=String.valueOf(s.charAt(i));
            }
        }
        return rev;
    }
}