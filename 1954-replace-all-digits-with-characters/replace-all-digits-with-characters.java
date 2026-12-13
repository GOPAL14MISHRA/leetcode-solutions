class Solution {
    public String replaceDigits(String s) {
        String result="";
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                result+=(char)((result.charAt(i-1))+(s.charAt(i)-'0'));
            }
            else{
                result+=s.charAt(i);
            }
        }
        return result;
    }
}