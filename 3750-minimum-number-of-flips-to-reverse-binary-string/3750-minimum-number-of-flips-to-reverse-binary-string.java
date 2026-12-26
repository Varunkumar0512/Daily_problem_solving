class Solution {
    public int minimumFlips(int n) {
        String str = Long.toString(n,2);
       String rev = new StringBuilder(str).reverse().toString();
       int count=0;
       for(int i=0;i<str.length();i++){
        if(str.charAt(i)!=rev.charAt(i)) count++;
       }
       return count;
    }
}