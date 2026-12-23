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

(0,30),(5,10),(15,20)



0--------------------------------------30
    5-----10      
                     15-----20


(0,30),(5,10),(15,20)
         ^

prev=(0,30)

time:O(nlogn)
space: O(1) but because of the sort it's O(n) creating an array of n element in the JVM

*/


/*

(0,5),(5,10),(15,20)
          p      ^ 
   0      1      2


*/

public boolean canAttendMeetings(List<Interval> intervals) {
	if(intervals.size() == 0) {
		return true;
	}

	Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));

	Interval previous = intervals.get(0);

	for(int i = 1; i < intervals.size(); i++) {
		Interval current = intervals.get(i);

		if(previous.end <= current.start) {
			previous = current;
		} else {
			return false;
		}

	}

	return true;
}
}










