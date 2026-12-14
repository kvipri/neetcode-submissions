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
        Collections.sort(intervals, (a,b)->Integer.compare(a.start, b.start));
        int max = 0 ,n =intervals.size();

        List<Integer> meetings = new ArrayList<>();
       
        
        for(Interval interval : intervals){
            meetings.removeIf(end -> end <= interval.start);
            meetings.add(interval.end);
            max = Math.max(max, meetings.size());
        }
        return max ;
    }
}
