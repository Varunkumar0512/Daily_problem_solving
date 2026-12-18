class Solution {
    public String concatHex36(int n) {
        String rev="";
        rev+=Integer.toHexString(n*n);
        rev+=Integer.toString(n*n*n,36);
        return rev.toUpperCase();
    }
}