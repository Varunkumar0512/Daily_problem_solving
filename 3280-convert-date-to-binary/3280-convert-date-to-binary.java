class Solution {
    public String convertDateToBinary(String date) {
       String [] ch = date.split("-");
       String year=Integer.toBinaryString(Integer.parseInt(ch[0]));
       String month=Integer.toBinaryString(Integer.parseInt(ch[1]));
       String d=Integer.toBinaryString(Integer.parseInt(ch[2]));
       return year+"-"+month+"-"+d;
    }
}