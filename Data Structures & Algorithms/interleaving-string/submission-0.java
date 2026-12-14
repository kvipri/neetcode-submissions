class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n1 = s1.length(), n2 = s2.length() , n3 = s3.length();
        if (n1 + n2 != n3) return false;
        Boolean dp[][] = new Boolean[n1+1][n2+1];
        return helper(dp, s1, s2, s3, 0 , 0 , 0);
    }

    public boolean helper(Boolean[][] dp , String s1, String s2, String s3, int i , int j, int k){
        if(i + j == s3.length()) return true;

        if(dp[i][j]!= null) return dp[i][j];

        boolean take = false; 
        boolean nottake  = false;

        if(i < s1.length() && s1.charAt(i) == s3.charAt(k)){
           take = helper(dp , s1 , s2, s3 , i + 1 , j , k + 1);
        }
        if(j < s2.length() && s2.charAt(j) == s3.charAt(k)){
           nottake = helper(dp , s1 , s2, s3 , i  , j + 1 , k + 1);
        }
        return dp[i][j] = take || nottake;
    }
}
