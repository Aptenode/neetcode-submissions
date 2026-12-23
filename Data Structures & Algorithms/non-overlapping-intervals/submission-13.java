class Solution {


/*
I'm thinking of course of interval manipulation.
First i need to sort them. And for that i need to find out if i have to sort by start value or end value.


[1,2],[2,4],[1,4]


1--2
   2--4
1-----4

[1,5],[2,6] [3,9]

1-----5
  2-----6
     3-----9

The best sort is to do it by start date. And so store the previous interval in tmp variable. If we detect overlapping interval i can add 1 to a counter and store the previous interval. Because we know that the current "must" be removed. and so we try to find non overlapping intervall and so compare the more distant intervall, so previous and next one not the current.

time: O(n) where n is the number of interval.
space: 0(1) we are going to use only primitive variable.


*/

private final static int START = 0;
private final static int END = 1;

/*
[1,4],[4,5],[4,6],[5,11]
                   ^
startPrev=4
endPrev=5
nbOverlapping=0


1----4
     4-5
     4--6
       5-------11
*/

public int eraseOverlapIntervals(int[][] intervals) {


	int nbOverlapping = 0;

	Arrays.sort(intervals, (a, b)-> Integer.compare(a[END], b[END]));

	int startPrev = intervals[0][START];
	int endPrev = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int startCurrent = intervals[i][START];
		int endCurrent = intervals[i][END];

		if(endPrev > startCurrent) {
			nbOverlapping++;
		} else {
			startPrev = startCurrent;
			endPrev = endCurrent;
		}
	}

	
	return nbOverlapping;
}



}














