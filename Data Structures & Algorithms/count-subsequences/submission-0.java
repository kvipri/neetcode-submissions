class Solution {
    public int numDistinct(String s, String t) {
        int n1 = s.length(), n2 = t.length();
        if(n2 > n1) return 0;
        Integer [][] dp = new Integer[n1+1][n2+1];

        return helper(dp ,s , t , 0 , 0) ;
    }

    public int helper(Integer[][]dp ,String s ,String t, int i ,int j){
        if(j == t.length()) return 1;
        
        if(i == s.length())return 0;
        
        if(dp[i][j]!= null)return dp[i][j];

        int p = 0, np=0;
        
        if(s.charAt(i) == t.charAt(j)){
            p = helper(dp, s, t, i + 1 , j + 1 );
        }
        np = helper( dp, s , t , i + 1 , j ); 
       
        return dp[i][j] = p + np ;
    }
}
