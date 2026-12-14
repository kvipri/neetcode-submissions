class Solution {
    boolean ans = false;

    public boolean exist(char[][] board, String word) {
        for(int i = 0 ; i< board.length; i++){
            for(int j = 0; j < board[0].length ;j ++){
                helper(board ,word , i , j ,new StringBuilder()) ;
                if (ans) return true;
            }
        }
        return ans;
    }

    private void helper(char[][] board, String word , int i , int j , StringBuilder sb){

        if(sb.length() == word.length()){
            ans = true ;
            return;
        }

        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return;
        }

        char ch = board[i][j];

        if(ch == '.' || ch!= word.charAt(sb.length()) ){
            return ;
        }

        

        sb.append(ch);

        board[i][j] ='.' ;

        helper(board,word, i + 1 , j , sb) ;
        helper(board,word, i -1, j , sb) ;
        helper(board,word, i, j - 1, sb) ;
        helper(board,word, i, j + 1 , sb) ;

        board[i][j] = ch ;
        sb.deleteCharAt(sb.length() - 1);
    }

}
