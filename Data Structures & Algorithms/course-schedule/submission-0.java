class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0 ; i < numCourses ; i ++ ){
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int prereq[] : prerequisites ){
            int first = prereq[0];
            int second = prereq[1];

            adj.get(second).add(first);
            indegree[first] ++ ;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0 ; i < numCourses ; i ++){
            if(indegree[i] == 0){
                queue.offer(i) ;
            }
        }

        int count = 0;

        while(!queue.isEmpty()){
            int node = queue.poll() ;
            count ++ ;

            for(int neighbor : adj.get(node)){
                indegree[neighbor] -- ;

                if(indegree[neighbor] == 0 ){
                    queue.offer(neighbor) ;
                }
            }
        }

        return count == numCourses;


    }
}
