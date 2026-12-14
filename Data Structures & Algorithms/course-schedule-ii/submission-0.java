class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[]res = new int[numCourses] ;
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];

           for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for(int []p : prerequisites){
            int second = p[0];
            int first = p[1];

            adj.get(first).add(second);
            indegree[second] ++ ;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0 ; i < numCourses ; i ++){
            if(indegree[i] == 0){
                queue.offer(i) ;
            }
        }

        int c = 0 ;

        while(!queue.isEmpty() ){
            int node = queue.poll();
            res[c ++] =node;
            for(int n : adj.get(node)){
                indegree[n] -- ;

                if(indegree[n] == 0 ){
                    queue.offer(n) ;
                }
            }

            if( c == numCourses - 1){
                queue.offer(node + 1);
            }

            if(c == numCourses){
                return res;
            }
        }
        return new int[]{};
    }
}
