class Solution {
    public boolean detectCapitalUse(String word) {
        if(word.equals(word.toUpperCase())||word.equals(word.toLowerCase())){
            return true;
        }
        String rev=word.substring(1);
        if(rev.equals(rev.toLowerCase())){
       return true;
        }
        return false;
    }
}