class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        Integer dp[][] = new Integer[text1.length()][text2.length()];
        return solve(text1 , text2 , 0 , 0, dp);   
    }

    public int solve(String s1 , String s2 , int i , int j, Integer[][] dp){
        if( i == s1.length() || j == s2.length()) return 0;

        if(dp[i][j]!= null)return dp[i][j];

        if(s1.charAt(i) == s2.charAt(j)){
            dp[i][j] = 1 + solve(s1, s2, i + 1, j+1,dp);
        }else{

        int match = solve(s1, s2, i + 1 , j,dp);
        int notmatch = solve(s1,s2, i , j + 1,dp);

        dp[i][j] = Math.max(match , notmatch );
        }

        return dp[i][j] ;
    }
}
