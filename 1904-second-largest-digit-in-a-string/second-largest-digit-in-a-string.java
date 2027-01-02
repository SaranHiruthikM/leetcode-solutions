class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int min = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = Character.getNumericValue(ch);
                if(num > max){
                    min = max;
                    max = num;
                }else if(num < max && num > min){
                    min = num;
                }
            }
        }
        return min;
    }
}