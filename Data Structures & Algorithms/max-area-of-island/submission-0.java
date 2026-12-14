class Solution {
    int maxarea = 0;
    public int maxAreaOfIsland(int[][] grid) {
        
        int n = grid.length;
        int m = grid[0].length ;

        for(int i =0 ;i < n; i++){
            for(int j = 0 ;j < m ; j++){
                if(grid[i][j] == 1){
                  int count = helper(grid, i , j , n , m);
                   maxarea = Math.max(count, maxarea);
                                      
                }
            }
        }
        return maxarea;
    }

    public int helper(int[][] grid , int i , int j , int n ,int m){

        if(i<0 || j< 0||j>=m ||i >= n ||grid[i][j] ==0){
            return 0;
        }

        grid[i][j] = 0;

        int count = 1;

       count = count + helper(grid, i + 1, j, n,m);
       count = count + helper(grid, i - 1, j, n,m);
       count = count +  helper(grid, i, j + 1, n,m) ;
       count = count +  helper(grid, i, j - 1, n,m) ;

       return count ;
    }
}
