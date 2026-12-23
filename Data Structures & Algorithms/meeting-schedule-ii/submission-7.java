class Solution {


/*

I'm thinking of interval manipulation, and so We have first to think of how to sort the input.


(6-30)
(0,40),(5,10),(15,20)]


    5----10    
       6----------------------30
                15----20
0---------------------------...--40

With the above exemple that's seems more intuitive to sort the input by start value.

I'm gonna use an min heap to store the nb of rooms and when the room can be free.
And so with a main loop, i'm gonna run through the input once. And with a neested loop i'm gonna remove the free room by comparing the minHeap.peek() with the current start value. If this is smaller I can remove it and add my current room inside.
Each time i'm gonna try to find a new record in terme of open room based on the min heap size.

time: O(nlogn) where n is the nb of intervals. We are going to sort them first. In addition we are going to run through all the input once so it's O(n) and each time in worst case we are going to do heap manipulation/usage that is going to cost log(n).

space: O(n) we are in worst case going to store the number of intervall as elem in the heap. In addition the sort method is going to create an array of size n in the JVM.
      

*/


/*

(0,40),(5,10),(15,20)
                ^

minHeap=20,40

nbRoomsRecord=2

*/

public int minMeetingRooms(List<Interval> intervals) {
	if(intervals.size() < 2) {
		return intervals.size();
	}

    Collections.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
	int nbRoomsRecord = 0;
	PriorityQueue<Integer> minHeap = new PriorityQueue<>();
	

	for(Interval interval: intervals) {
		
		while(!minHeap.isEmpty() && interval.start >= minHeap.peek()) {
			minHeap.remove();
		}

		minHeap.add(interval.end);
		nbRoomsRecord = Math.max(nbRoomsRecord, minHeap.size());
	}

	return nbRoomsRecord;
}
}








