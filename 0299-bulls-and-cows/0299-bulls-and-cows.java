class Solution {
    public String getHint(String secret, String guess) {
        int b=0,c=0;
        int [] f= new int[10];
     
        for(int i=0;i<secret.length();i++){
            f[secret.charAt(i)-'0']++;
        }
        for(int i=0;i<guess.length();i++){
           
            if(secret.charAt(i)==guess.charAt(i)){
                b++;
                f[guess.charAt(i)-'0']--;    
            }
           
        }
        for(int i=0;i<guess.length();i++){
           
            if(secret.charAt(i)!=guess.charAt(i)){
                 int dig=guess.charAt(i)-'0';
                 if(f[dig]>0){
                    c++;
                    f[dig]--;
                 }
            }
        }
        return b+"A"+c+"B";
    }
}