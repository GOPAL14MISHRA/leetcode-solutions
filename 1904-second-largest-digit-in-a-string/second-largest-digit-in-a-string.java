class Solution {
    public int secondHighest(String s) {
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
               int num=ch-'0';
               if(num>max){
                secondMax=max;
                max=num;
               }else if(num<max && num>secondMax){
                    secondMax=num;
               }
            }
        }
        return secondMax==Integer.MIN_VALUE?-1:secondMax;
    }
}