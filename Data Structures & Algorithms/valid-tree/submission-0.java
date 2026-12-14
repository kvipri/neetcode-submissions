class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        
        if (edges.length != n - 1) {
            return false;
        }

        for(int i = 0 ;i < n ; i++){
            adj.add(new ArrayList<>());
        }

        
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        Stack<Integer> stack = new Stack<>();
        boolean[] vis = new boolean[n];

        stack.push(0);
        vis[0] = true;
        int count = 0;

        while(!stack.isEmpty()){
            int node = stack.pop();
            count ++ ;

            for(int neighbor : adj.get(node)){

                if( !vis[neighbor]){
                    vis[neighbor] = true ;
                    stack.push(neighbor);
                }
            }
        }
        return count ==  n ;
    }
}
