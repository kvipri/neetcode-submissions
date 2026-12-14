class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int p =0;
        int n = nums.length;
        int res[] = new int[n - k + 1];

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for(int right = 0;right < n ; right ++){
            heap.add(new int[]{nums[right],right});

//record max once window is complete

        while( !heap.isEmpty() && heap.peek()[1] <= right - k){
            heap.poll();
        }
    //We need at least k elements to form a complete window.
        if(right >= k - 1 ){
            res[right - k + 1 ] = heap.peek()[0];
        }
       
    }
        return res;

    }
}
