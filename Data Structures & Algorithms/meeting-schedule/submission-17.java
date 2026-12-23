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

/*
I'm thinking of using an iterative approach and sorting first the input by interval start date. And after if there is any overlapping intervall so by comparing the previous end value with current start value i'm gonna return false.

time: O(nlogn)
space: O(n) the sorting methode is going to create an input array in the JVM of the size of the input

*/


/*

(0,30),(5,10),(15,20)


*/

public boolean canAttendMeetings(List<Interval> intervals) {
	if(intervals.size() == 0) {
		return true;
	}

	Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));

	Interval prevInterval = intervals.get(0);

	for(int i = 1; i < intervals.size(); i++) {
		Interval currInterval = intervals.get(i);
		if(prevInterval.end > currInterval.start) {
			return false;
		}

        prevInterval = currInterval;
	}
	
	return true;
}
}
