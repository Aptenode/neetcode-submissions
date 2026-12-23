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

First i'm thinking of interval manipulation and so the fact that we have to sort the input.


(0,30),(5,10),(15,20)


 0--------------------------------...-----30

         5------10
                        15------20       

My intuition is to sort them by start value, because we want to know each time if the previous meeting is finished before starting a new one. I could work i think by sorting them by end time because we could still detect overlapping interval but it's counter intuitive.


time: O(nlogn) where n is the number of interval. We are going to sort them in addition to run through them.
space: O(n) because off the sorting method it's going to create an array in the JVM memory of the size if the input.

*/



/*

           (0,30),(5,10),(15,20)
              ^    
prevStart 0 
prevEnd

*/

public boolean canAttendMeetings(List<Interval> intervals) {
	if(intervals.size() < 2) {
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













