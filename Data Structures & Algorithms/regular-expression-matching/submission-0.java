class Solution {
    public boolean isMatch(String s, String p) {
        int n1 = s.length(), n2 = p.length();
        Boolean[][] dp = new Boolean[n1+1][n2+1];
        return helper(dp, s, p , 0, 0);
        
    }

    public boolean helper(Boolean [][]dp , String s ,String p , int i , int j){

        boolean dot=false, star =false;
        boolean res;

        if (j == p.length()) return i == s.length();

        if(dp[i][j]!= null) return dp[i][j];

        dot = i < s.length() && (s.charAt(i)== p.charAt(j) || p.charAt(j) == '.');
        
        if (j + 1 < p.length() && p.charAt(j + 1) == '*'){
               boolean zero = helper(dp, s, p, i, j + 2);                // skip "x*"
            boolean more = dot && helper(dp, s, p, i + 1, j);  // consume one, stay on x*
            res = zero || more;
        } else {
            res = dot && helper(dp, s, p, i + 1, j + 1);
        }
        
        return dp[i][j] = res;
    }
}
