class Solution {
    public int countSeniors(String[] details) {
        int s=0;
        for(String d:details){
            int age = Integer.parseInt(d.substring(11,13));
                if(age>60){
                    s++;
                }
            
        }
        return s;
    }
}