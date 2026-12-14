class Solution {
    public int swimInWater(int[][] grid) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
    (a, b) -> Integer.compare(a[0], b[0])
);
        int n =grid.length;
        boolean vis[][] = new boolean[n][n];
        int dir[][] = {{0,1},{0, -1},{1,0},{-1,0}};

        pq.offer(new int[]{grid[0][0], 0 , 0});

        while(!pq.isEmpty()){
            int[] current = pq.poll();

            int time = current[0];
            int row = current[1];
            int col = current[2];

            if(vis[row][col]) continue;

            vis[row][col] = true ;

            if(row == n-1 && col == n - 1) return time;

            for(int[] d : dir){
                int nr = row + d[0];
                int nc = col + d[1];

                if(nr >= 0 && nc >=0 && nr < n && nc < n && !vis[nr][nc]){
                    int newt = Math.max(time , grid[nr][nc]);
                    pq.offer(new int[]{newt , nr , nc});
                }
            }
        }
        return -1;
    }
}
