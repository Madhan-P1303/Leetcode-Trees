class Solution {
    public String replaceDigits(String s) {
        String res ="";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                res+=ch;
            }else{
                char prev = s.charAt(i-1);
                res+=(char)(prev+(s.charAt(i)-'0'));
            }
        }
        return res;
    }
}