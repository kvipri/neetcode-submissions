class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length ;

//add all treasure index to queue
        Queue<int[]> queue = new LinkedList<>();

        for(int i =0;i<n;i++){
            for(int j = 0 ; j < m ; j ++){
                if( grid[i][j] == 0){
                    queue.offer(new int[]{ i , j }) ;
                }
            }
        }

        int[][] directions = { {-1, 0 },{ 1, 0}, {0, -1},{0,1 }};
        while(!queue.isEmpty()){
            int[] cell = queue.poll();
            int r = cell[0] ;
            int c = cell[1];

            for(int[] dir : directions){
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr < 0 || nc < 0 || nr >= n || nc >= m) {
                    continue;
                }

                if(grid[nr][nc]!= Integer.MAX_VALUE){
                    continue ;
                }

                grid[nr][nc] = grid[r][c] + 1 ;
                queue.offer(new int[]{nr , nc});
            }
        }

    }
}
