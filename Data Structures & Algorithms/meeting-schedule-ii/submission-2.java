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
I'm thinking to count the number of overlapping interval, and so that is the number of room required



(0,40),(5,10),(15,20)

1 + 1

(0,40),(3,30),(15,20)
3

(0,6),(5,10),(10,20)
1 + 1

(0,6),(2,4),(3,5)


(0, 10), (2, 20), (11, 30)
  1                1         

[11,20]
record=2

I'm gonna sort the intervals by start values. And after that running through each of them and compare intervals[i] with intervals[i - 1] and check if they are overlapping. With a counter we can count the number of overlapping interval + 1 to determin the required number of room. 

time: O(nlogn) where n is the number of intervals. We are going to sort them once. In addition we are going to run through them once too. O(nlogn) + O(n) => O(nlogn) 

space: O(n) we need as auxiliary space only primitive variable so O(1) but due to sorting it's going to create an array of size n in the JVM, corresponding to the size of the input.


After talking together.

I have to save the used room and the time where each of them are released. So i could use maybe a heap. And each time I try to update the heap and get a new record based on the heap size.

So i'm gonna have a main loop running through each interval. And an nested loop in charge removing the free room (all value which are < to the start value of the current interval), and at the end i could insert my new room based on the end value of the current interval.
And try to find a new record.

time: O(n) I'm gonna run through all the interval once.
space: O(n) due to the heap in worst case of the number of the intervals.

*/


/*
(2, 20) (11, 30) (0, 10)


(0, 11) (2, 20) (10, 30) 
                  ^

[10,20]
nbRooms=2
*/


public int minMeetingRooms(List<Interval> intervals) {
	if(intervals.size() < 2) {
		return intervals.size();
	}
	
	int nbRooms = 0;
	Collections.sort(intervals, (a,b) -> Integer.compare(a.start, b.start));

	PriorityQueue<Integer> minHeap = new PriorityQueue<>();

	for(Interval interval: intervals) {

		while(!minHeap.isEmpty() && minHeap.peek() <= interval.start) {
			minHeap.remove();
		}

		minHeap.add(interval.end);

		nbRooms = Math.max(nbRooms, minHeap.size());
	}

	return nbRooms;
}
}














