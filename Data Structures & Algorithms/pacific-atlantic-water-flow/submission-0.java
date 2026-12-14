class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res = new ArrayList<>();
 
        int n = heights.length;
        int m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        for(int i =0; i<heights.length; i++){
            helper(heights, i , 0 , pacific);
            helper(heights , i , m - 1, atlantic);
        }

          for (int j = 0; j < m; j++) {
            helper(heights, 0, j, pacific);
            helper(heights, n - 1, j, atlantic);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    res.add(Arrays.asList(i, j));
                }
            }
        }
        return res;
    }

    public void helper(int[][] heights, int i ,int j, boolean[][] visited ){
        int n = heights.length;
        int m = heights[0].length;

        if (i < 0 || j < 0 || i >= n || j >= m || visited[i][j]) {
            return;
        }

        visited[i][j] = true;

         int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int[] dir : directions) {
            int x = i + dir[0];
            int y = j + dir[1];

            if(x>=0 && y>=0 && x<n && y<m && heights[x][y] >= heights[i][j]){
                helper(heights , x , y , visited);
            }
        }
    }
}
