class Solution {
    public int[] findRedundantConnection(int[][] edges) {
         int n = edges.length;
         List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0 ;i <= n; i++){
            adj.add(new ArrayList<>());
        }

        
        for (int[] edge : edges) {
            boolean[] vis = new boolean[n + 1];

            if(dfs(edge[0] , edge[1] , adj , vis)){
                return edge ;
            }
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        return new int[0];

    }

    public boolean dfs(int node , int target , List<List<Integer>>adj , boolean[] vis){

          if (node == target) {
            return true;
        }

        vis[node] = true ;

        for(int neighbor: adj.get(node)){
            if(!vis[neighbor]){
                if(dfs(neighbor , target ,  adj, vis)){
                    return true;
                }
            }
        }

        return false;
    }
}
