class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char [][]board = new char[n][n];

//fill entire rows with '.'
        for(int i = 0 ; i < n ; i ++){
            Arrays.fill(board[i] , '.');
        }

        helper( board , ans , 0 , n);
        return ans ;
    }

    public void helper(char[][] board ,  List<List<String>> ans , int row , int n){
        
        if( row == n){
            List<String> res= new ArrayList<>();

            for(char[] charArray : board){
                res.add(new String(charArray));
            }

            ans.add(res);
            return;

        }

        for(int col = 0 ; col < n ; col ++){
            if(isValid(board , row , col , n)){
                board[row][col] = 'Q';

                helper(board, ans , row + 1 , n) ;

                board[row][col] = '.' ;
            }
        }
    }
    private boolean isValid(char[][] board , int row, int col , int n){
        //check same col diff rows  r+1 c
        for(int i = row -1  ; i>=0 ;i --){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

    //check r-1  c-1 upper left diag
        for(int i = row - 1 , j = col - 1 ; i>=0 && j>=0 ;i -- , j --){
             if(board[i][j] == 'Q'){
                return false;
            }
        }

        //check upper rt diagonal r -1 c+1

        for(int i = row - 1 , j = col + 1 ; i>=0 && j < n ; i-- , j ++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true ;
    }
}
