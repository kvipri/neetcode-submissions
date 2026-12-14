class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        //count and store freq:  key-num, value - freq
        Map<Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            map.merge(num ,1, Integer::sum);
        }

        //take heap store min freq top .if size exceeds k then pop top(least freq) min heap(sort with value keeping that least value freq is at top from map) 
        // key - num , val -freq 
        PriorityQueue<Map.Entry<Integer,Integer>> minheap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            minheap.offer(entry);

            if(minheap.size()>k){
                minheap.poll();
            }
        }

        return minheap.stream()
                      .mapToInt(Map.Entry::getKey)
                      .toArray();
    }
}
