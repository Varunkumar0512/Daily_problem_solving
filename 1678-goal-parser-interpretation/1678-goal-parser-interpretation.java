class Solution {
    public String interpret(String command) {
        String rev="";
        for(int i=0;i<command.length();){
            if(command.startsWith("G",i)){
                rev+="G";
                i++;
            }
            else if(command.startsWith("()",i)){
                rev+="o";
                i+=2;
            }
            else if(command.startsWith("(al)",i)){
                rev+="al";
                i+=4;
            }
        }
        return rev;
    }
}