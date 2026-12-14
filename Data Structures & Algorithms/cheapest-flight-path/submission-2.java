class Solution {
    Map<Integer, List<int[]>> adj = new HashMap<>();
    int minCost = Integer.MAX_VALUE;

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        for(int[] flight : flights){
            adj.computeIfAbsent(flight[0] , x -> new ArrayList<>()).add(new int[]{flight[1], flight[2]});
        }

        dfs(0,src, dst, k,0);

        return minCost == Integer.MAX_VALUE ? -1 : minCost;
    }

    private void dfs(int stops, int src, int dst, int k,int cost){
        if(src == dst){
            minCost = Math.min(minCost, cost);
            return;
        }

         // Pruning
        if(cost >= minCost) return;

        if(stops > k){
            return;
        }
        
        List<int[]> neighbors = adj.get(src);

        if(neighbors == null) return;

        for(int[] flight : neighbors){
            int next = flight[0];
            int price = flight[1];

            dfs(stops + 1, next ,dst, k, cost + price);
        }
    }
}
