class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length ;
        int fresh = 0, min = 0;
        Queue<int[]> queue = new LinkedList<>();

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j ++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i , j});
                }else if( grid[i][j] == 1){
                    fresh ++;
                }
            }
        }

        int[][] directions = {{ 1, 0} ,{-1,0} ,{0,1},{0, -1}};
        int cnt =  0 ;
        while(!queue.isEmpty() && fresh  >  0 ){
            int size = queue.size();

        for (int i = 0; i < size; i++) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

        for(int []dir : directions){
            int nr = r + dir[0];
            int nc = c + dir[1];

             if (nr < 0 || nc < 0 || nr >= n || nc >= m) {
                    continue;
                }

            if(grid[nr][nc] != 1){
                continue;
            }
            
            grid[nr][nc] = 2 ;
            queue.offer(new int[]{nr ,nc});
            fresh -- ;
        }
        }
        min ++ ;
        }
        return fresh == 0 ? min : -1 ;
    }
}
