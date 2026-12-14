class Solution {
   
    public int minCostConnectPoints(int[][] points) {
       int n =points.length;

       boolean[] vis = new boolean[n];
       PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        //cost, index
        pq.offer(new int[]{0,0});

        int res = 0,count =0;

        while(!pq.isEmpty() &&  count < n){
            int[] current = pq.poll();

            int cost = current[0];
            int u = current[1];

            if(vis[u]){
                continue;
            }

            vis[u] = true;
            res = res + cost;
            count ++;

            for(int v =0 ;v < n ; v ++){
                if(!vis[v]){
                    int dis = Math.abs(points[u][0] - points[v][0]) + Math.abs(points[u][1] - points[v][1]); 

                    pq.offer(new int[]{dis , v});
                }
            }
        }
        return res ;
    }
}
