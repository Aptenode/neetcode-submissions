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

I'm thinking of sorting the intervals by interval end. And after that running through the list and each time compare the previsous with the current. In fact if we find any overlapping intervales, it's going to be false.

time: O(nlogn) where n is the length of the input.
space: O(n) because of the sort method that is going to use an array of the size of the input in the JVM.

*/





private final static int START = 0;
private final static int END = 1;


/*

[(5,10),(0,3),(3,6)]
[(0,3),(3,6)(5,10),]


*/

public boolean canAttendMeetings(List<Interval> intervals)  {
    if(intervals.size() == 0) {
        return true;
    }

    Collections.sort(intervals, (a, b) -> a.start - b.start);

	Interval previous = intervals.get(0);

	for(int i = 1; i < intervals.size(); i++) {
		Interval current = intervals.get(i);

		if(previous.end > current.start) {
			return false;
		}
		previous = current;
	}
	
	return true;

}
}








