// Roman to Interger --leetCode 
class Solution {
    public int romanToInt(String s) {
        int sum = 0;
        for(int i=0;i<s.length();i++){
            int curVal = helperFn(String.valueOf(s.charAt(i)));
            if(i+1<s.length()){
                int nextVal = helperFn(String.valueOf(s.charAt(i+1)));
                if(curVal<nextVal){
                    sum -= curVal;
                }else{
                    sum+=curVal;
                }
            }else{
                    sum+=curVal;
                }
        }
        return sum;
    }
    public static int helperFn(String k){
        if(k.equals("I")){
            return 1;
        }else if(k.equals("V")){
            return 5;
        }
        else if(k.equals("X")){
            return 10;
        }
        else if(k.equals("L")){
            return 50;
        }
        else if(k.equals("C")){
            return 100;
        }else if(k.equals("D")){
            return 500;
        }
        else if(k.equals("M")){
            return 1000;
        }else 
            return 0;
    }
}
