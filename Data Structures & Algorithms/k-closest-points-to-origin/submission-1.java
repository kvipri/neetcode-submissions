class Solution {
    public int[][] kClosest(int[][] points, int k) {
        /*Insert each point into a max heap based on squared distance.
If heap size exceeds k, remove the farthest point.
After processing all points, the heap contains the k closest points.*/
        //allot pq in terms of distance, high dis at root
        PriorityQueue<int[]> pq = new PriorityQueue<>((a , b) -> {
            int d1 = a[0] * a[0] + a[1] * a[1];
            int d2 = b[0] * b[0] + b[1] * b[1];

            return Integer.compare(d2,d1);
        });

        //offer points to pq
        for(int[] p : points){
            pq.offer(p);

            if(pq.size() > k){
                pq.poll();
            }
        }

// find k most
        int[][] res = new int[k][2];

        int i;
        for(i = 0 ;i<k;i++){
            res[i] = pq.poll();
        }

        return res;


    }
}
