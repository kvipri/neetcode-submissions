class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
         List<int[]> res = new ArrayList<>();
         int n = intervals.length ;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int prevfirst = intervals[0][0];
        int prevnext = intervals[0][1];

        for(int[] interval : intervals){
            //if interval >= prev last -- no overlap add as is 
            if(interval[0] >= prevnext){
                res.add(new int[]{prevfirst, prevnext});

                prevnext = interval[1];
                prevfirst = interval[0];
            }else{
                if (interval[1] < prevnext) {
                    prevfirst = interval[0];
                    prevnext = interval[1];
                }
            }
        }

        res.add(new int[]{prevfirst, prevnext});
        int size = res.size();

        return n - size;
    }
}
