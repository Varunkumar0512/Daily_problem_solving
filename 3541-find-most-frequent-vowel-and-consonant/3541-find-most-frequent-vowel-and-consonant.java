class Solution {
    public int maxFreqSum(String s) {
       int max1=0,max2=0;
       int count1=0,count2=0;
       for(int i=0;i<s.length();i++){
        int c=0;
        for(int j=0;j<s.length();j++){
            if(s.charAt(i)==s.charAt(j)){
                char ch=s.charAt(i);
                    if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                        c++;
                        if(c>max1){
                            max1=c;
                        }
                    }
                    else{
                        c++;
                        if(c>max2)
                        max2=c;

                    }
                }
            
        }
       }
       return max1+max2;
    }
}