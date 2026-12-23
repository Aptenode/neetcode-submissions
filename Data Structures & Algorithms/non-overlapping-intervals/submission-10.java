class Solution {

/*
I'm thinking of intervals and so first I need to sort them.


[[1,2],[2,4],[1,4]]

based on the sample above, we need to sort the intervals, by the end values of intervals.


We are going with a main loop to run through each intervals once.
We are first, going to use a temp variable to store intervals[0]
We are going to start at index one.
Each time we are going to compare if the prevEnd < currentStart
if it's not we are going to add +1 to our counter.

time: O(nlogn) because of the sort in addition we are going to run through each intervals once but it's still O(nlogn)
space O(n) the sort method is going to need space array  in the JVM.

*/

private final static int START = 0;
private final static int END = 1;


/*

[1,11],[2,12],[11,22],[1,100]
                       ^

*/
public int eraseOverlapIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[END], b[END]));


	int counter = 0;

	int prevStart = intervals[0][START];
	int prevEnd = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int currStart = intervals[i][START];
		int currEnd = intervals[i][END];

		if(prevEnd > currStart) {
			counter++;
		} else {
			prevStart = currStart;
			prevEnd = currEnd;
		}
		
		
	}

	return counter;
}}
