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

time: O(nlogn)
space: O(n)

(0,40),(5,10),(15,20)
               ^
0--------------------------------------40
     5----10
                15----20

minHeap[40,20]
record=2
*/

public int minMeetingRooms(List<Interval> intervals) {
	if(intervals.size() < 2) {
		return intervals.size();
	}

	int record = 0;
	Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
	PriorityQueue<Integer> minHeap = new PriorityQueue<>();
	
	for(Interval interval: intervals) {
		if(!minHeap.isEmpty() && interval.start >= minHeap.peek()) {
			minHeap.remove();
		}
		
		minHeap.add(interval.end);
		record = Math.max(record, minHeap.size());
	}

	return record;	
}
}





















