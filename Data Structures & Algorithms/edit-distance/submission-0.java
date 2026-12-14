class Solution {
    public int minDistance(String word1, String word2) {
        int n1 = word1.length(), n2 = word2.length();
        Integer dp[][] = new Integer[n1][n2];
        return helper(dp , word1,word2, 0 , 0 );
    }

    public int helper(Integer[][] dp , String word1, String word2 , int i , int j ){
       

        if(j == word2.length()) return word1.length() - i;
        if(i == word1.length()) return word2.length() - j ;

        if(dp[i][j]!= null)return dp[i][j];

        int op ;
        
        if( word1.charAt(i)== word2.charAt(j)){
           op = helper(dp, word1,word2,i+1, j+1 );
        }else{
            int insert = helper(dp , word1, word2 , i , j + 1 );
            int delete = helper(dp , word1, word2 , i + 1 , j );
            int replace = helper(dp , word1, word2 , i + 1 , j + 1);

            op = 1 + Math.min(insert, Math.min(delete , replace));
        }      
        
        return dp[i][j] = op;
    }

    }
