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
    public boolean canAttendMeetings(List<Interval> intervals) {
if (intervals == null || intervals.size() <= 1) {
            return true;
        }

        // 1. Sort the intervals by their start times
        Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));

        // 2. Iterate through and check for overlaps
        for (int i = 1; i < intervals.size(); i++) {
            Interval current = intervals.get(i);
            Interval previous = intervals.get(i - 1);
            
            // If the current meeting starts before the previous one ends
            if (current.start < previous.end) {
                return false;
            }
        }

        return true;
    }
}
