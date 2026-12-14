/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        Collections.sort(intervals, (a,b) ->Integer.compare(a.start, b.start));
        int max = 0 ,n =intervals.size();

       if(intervals.isEmpty()) return 0;
       
       PriorityQueue<Integer> pq = new PriorityQueue<>();
       pq.add(intervals.get(0).end);
    
        for( int i = 1; i < intervals.size(); i++){
            Interval interval = intervals.get(i);

            if(interval.start >= pq.peek()){
                pq.poll();
            }

            pq.add(interval.end);
        }
        return pq.size();
    }
}
