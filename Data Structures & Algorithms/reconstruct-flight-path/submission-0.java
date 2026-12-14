class Solution {
    Map<String , PriorityQueue<String>> adj = new HashMap<>();
    List<String> res = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for(List<String> ticket : tickets){
            adj.computeIfAbsent(ticket.get(0), x-> new PriorityQueue<>()).offer(ticket.get(1));
        }

        dfs("JFK");

        Collections.reverse(res);

        return res;
    }

    private void dfs(String airport){
        PriorityQueue<String> pq = adj.get(airport);

        while(pq!= null && !pq.isEmpty()){
            String neighbor = pq.poll();
            dfs(neighbor) ;
        }
        res.add(airport);
    }
}
