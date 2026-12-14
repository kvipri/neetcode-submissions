class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);

        for(char ch : tasks){
            freq[ch - 'A'] ++ ;
        }

        for(int f: freq){
            if(f > 0){
                pq.offer(f);
            }
        }

        //cooldown queue 
        int time =0;
        Queue<int[]> q = new LinkedList<>();

        while(!pq.isEmpty() || !q.isEmpty()){
            
            if(!q.isEmpty() && q.peek()[1] == time){
                pq.offer(q.poll()[0]);
            }

            if(!pq.isEmpty()){
                int f = pq.poll();
                f --;

                if(f > 0){
                    q.offer(new int[]{f , time + n + 1});
                }
            }
            time ++;
        }

        return time ;
        

    }
}
