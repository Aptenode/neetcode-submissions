class Solution {

/*
time: O(nlogn)
space: O(1)


[1,2][1,4][2,4][3,4],
                 ^

[5,10][10,20][1,100]
previousStart=
previousEnd=
nb=0
*/

private final int START = 0;
private final int END = 1;

public int eraseOverlapIntervals(int[][] intervals) {
	Arrays.sort(intervals, (a, b) -> Integer.compare(a[END], b[END]));

	int nbOverlapping = 0;

	int previousStart = intervals[0][START];
	int previousEnd = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int currentStart = intervals[i][START];
		int currentEnd = intervals[i][END];

		if(previousEnd <= currentStart) {
			previousStart = currentStart;
			previousEnd = currentEnd;
		} else {
			nbOverlapping++;
		}
	}


	return nbOverlapping;
}
}
