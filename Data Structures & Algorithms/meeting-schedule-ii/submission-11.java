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
space:O(n)

(0------------------------------...-------40)
        (5-------15)
                 (15--------20)

[20,40]
record=2;
*/

public int minMeetingRooms(List<Interval> intervals) {
	Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
	
	PriorityQueue<Integer> minHeap = new PriorityQueue<>();
	
	int record = 0;

	for(Interval interval: intervals) {
		while(!minHeap.isEmpty() && minHeap.peek() <= interval.start) {
			minHeap.remove();
		}

		minHeap.add(interval.end);

		record = Math.max(record, minHeap.size());
	}


	return record;
}
}
