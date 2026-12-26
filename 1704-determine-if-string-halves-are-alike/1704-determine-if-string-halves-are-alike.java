class Solution {
    public boolean halvesAreAlike(String s) {
        int n=s.length();
        n=n/2;
        String str1=s.substring(0,n);
        String str2=s.substring(n);
        int c1=0,c2=0;
        str1=str1.toLowerCase();
        str2=str2.toLowerCase();
        for(int i=0;i<str1.length();i++){
            char ch=str1.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                c1++;
            }
        }
         for(int i=0;i<str2.length();i++){
            char ch=str2.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                c2++;
            }
        }
return c1==c2;
    }
}