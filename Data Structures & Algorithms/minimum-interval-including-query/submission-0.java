class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[] res = new int[queries.length];
        //sort intervals based on start
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int n = queries.length;
        int[][] q = new int[n][2]; //query and original index

        // store query and original index
        for(int i =0 ;i< n;i++){
            q[i][0] = queries[i];
            q[i][1] = i ;
        }

        //sort queries 2d via start
        Arrays.sort(q ,(a,b)-> Integer.compare(a[0], b[0]));

        // interval length, interval end...bcz start>= q
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int i = 0;

        for(int j = 0; j < n ; j ++){
            int query = q[j][0];
            while(i < intervals.length && query >= intervals[i][0]){
                int length = intervals[i][1] - intervals[i][0] + 1;
                pq.add(new int[]{length , intervals[i][1]});
                i ++;
            }

            while(!pq.isEmpty() && pq.peek()[1] < query){
                pq.poll();
            }

            res[q[j][1]] = pq.isEmpty()? -1 : pq.peek()[0];
        }

        return res;       

    }
}
