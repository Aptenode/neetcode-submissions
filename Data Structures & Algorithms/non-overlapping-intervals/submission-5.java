class Solution {


/*
I'm thinking of using an iterative approach.
I need to first sort intervals by end value. And after that running through it and compare the previous end with the current start. If there is the previous is smaller i Don't have to skip it. If it is the opposite, i have to skip the current intervall and keep the previous. And so each time i'm skipping an intervall i can increase a counter.


time: O(nlogn) because of the sorting, n corresponding to the length of the input. In addition we are going to run through the array once so O(n).

space: O(n) the sorting methode is going to create an input array in memory in the JVM of the size of the input. Alongside, we are going to use only primitive variable.


[1,3][3,4][1,100],


1--3
 2-3
   3--4
1 ----- 100


*/

private final static int START = 0;
private final static int END = 1;

public int eraseOverlapIntervals(int[][] intervals) {
	Arrays.sort(intervals, (a, b) -> Integer.compare(a[END], b[END]));

	int nbOverlapping = 0;

	int startPrev = intervals[0][START];
	int endPrev = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int startCurr = intervals[i][START];
		int endCurr = intervals[i][END];

		if(endPrev > startCurr) {
			nbOverlapping++;
			continue;
		}

		startPrev = startCurr;
		endPrev = endCurr;
	}

	return nbOverlapping;
}
}









