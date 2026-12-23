class Solution {

/*
I'm thinking of an iterative approach. Where first we sort the interval by the end value of each of them.

We are going after that to compare the previous interval and the current. If the previous end is Superior than the current start we have overlapping interval and we have to keep the previous and compare it to the next one.
At the end we just need to return the nb of overlapping intervals.





[1,100][1,2],[1,4],[2,4],


time : O(nlogn) where n is the number of intervals. We are going to sort them and after run on each of them once.

space: O(n) we are going to use only primitive variable but the sorting methode is going to need an array of the size of the input so it's O(n) in the JVM.


*/

private final static int START = 0;
private final static int END = 1;


/*
[1,2],[1,4],[2,4],[1,100]
                   ^
startPrev=2
endPrev=4
nbOverlapping=0
*/

public int eraseOverlapIntervals(int[][] intervals) {
	Arrays.sort(intervals, (a, b) -> Integer.compare(a[END],b[END]));  


	int startPrev = intervals[0][START];
	int endPrev = intervals[0][END];

	int nbOverlapping = 0;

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








