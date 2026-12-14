class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> adj = new HashMap<>();

        for(int[] time : times){
            adj.computeIfAbsent(time[0] , x -> new ArrayList<>()).add(new int[]{time[1] , time[2]}) ;
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

//min heap of time , dest node
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));

        pq.offer(new int[]{0 , k});

        while(!pq.isEmpty()){
            int[] current = pq.poll();

            int currentTime = current[0];
            int node = current[1];

            if(currentTime > dist[node]){
                continue;
            }

            if(!adj.containsKey(node)){
                continue;
            }

            for(int[] neighbor : adj.get(node)){
                int nextNode = neighbor[0] ;
                int weight = neighbor[1] ;

                int newTime = weight + currentTime;

                if(newTime < dist[nextNode]){
                    dist[nextNode] = newTime ;
                    pq.offer(new int[]{newTime , nextNode});
                }
            }
        }

        int result = 0;
        for(int i = 1 ; i<=n ; i++){
            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }

            result = Math.max(result, dist[i]);
        }

        return result;
      
       
    }
}
