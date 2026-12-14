class Solution {
    public boolean checkValidString(String s) {
        int open =0,close =0;
        for(char ch : s.toCharArray()){
            if(ch == ')'){
                open --;
                close = Math.max(close - 1, 0);
            }else if (ch == '('){
                open ++;
                close ++ ;
            }else{
                open ++; // Treat '*' as '('
                close = Math.max(close - 1, 0); // Treat '*' as ')' (or empty if close is 0)
            }

            if (open < 0) {
                return false;
            }
        }
        return close == 0;
    }
}
