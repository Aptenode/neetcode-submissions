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

I'm thinking off intervall, the first thing is to sort the input. Based on the bellow sample we can sort it by interval' value start or end. I think it's more logic to sort it by start value.

With a main loop I'm gonna detect if there is any overlapping interval. If there is some i'm gonna stop the process and return false.

,(5,10),(15,20)(0,30)


time: O(nlogn) where n is the length of the input, because of the sorting method. In addition we run through all input once so it's O(nlogn) + O(n) = O(nlogn)

space: O(n) we are going to need an temporary array in the JVM due to sort methode, Alongside, we need only primitive variable.
*/


/*

(0,30),(5,10),(15,20)
         ^




*/

public boolean canAttendMeetings(List<Interval> intervals) {

	if(intervals.size() == 0) {
		return true;
	}

	Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
	
	int prevStart = intervals.get(0).start;
	int prevEnd = intervals.get(0).end;
	
	for(int i = 1; i < intervals.size(); i++) {
		int currentStart = intervals.get(i).start;
		int currentEnd = intervals.get(i).end;
		
		if(prevEnd > currentStart) {
			return false;
		}
		prevStart = currentStart;
		prevEnd = currentEnd;
	}


	return true;


}
}
