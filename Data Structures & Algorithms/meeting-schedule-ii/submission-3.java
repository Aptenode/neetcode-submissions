class Solution {

/*

(0,40),(5,10),(15,20)
   
0 --------------------------...-- 40
     5-----10
               15-----20

I'm thinking of sorting the intervall first by start value.
With a min heap we can store the time which each open room is going to be free again.
And so each time we cross a new intervall we can clear the expire room in the min heap and add the current. And each time find a new record based on the heap size.


time: O(nlogn) because of begining sort we are going to have O(nlogn) time complexity. In addition, we are going to run through each interval once that cost O(n). In addition we are going to do some heap manipulation costing O(log n).

space: O(n) we can in worst case have a heap of the size of number of intervals. 

*/


/*

0 --------------------------...-- 40
     5-----10
               15-----20


(0,5),(5,10),(15,20)
    ^ 
   
nbRooms=2
minHeap=[20,40]
*/


public int minMeetingRooms(List<Interval> intervals) {

	Collections.sort(intervals, (a, b)-> Integer.compare(a.start, b.start));

	int nbRooms = 0;

	PriorityQueue<Integer> minHeap = new PriorityQueue<>();

	for(Interval interval: intervals) {

		while(!minHeap.isEmpty() && interval.start >= minHeap.peek()) {
			minHeap.remove();
		}
		
		minHeap.add(interval.end);
		nbRooms = Math.max(nbRooms, minHeap.size());
	} 

	return nbRooms;
}
}