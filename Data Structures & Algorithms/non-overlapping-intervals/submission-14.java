class Solution {

/*

I'm thinking of interval manipulation, the first thing that we have to do its sorting them.

[[1,4][1,2],[2,4]]

 1-----4
 1--2
    2--4


Based on the right sort. We just need to count the number of overlapping interval.
I have the intuition that we have to sort them by end values. Because with the above sample. If we sort them by start date we are going to count two overlapping.
So I'm going to use an tmp variable to store the previous or the first one. And each time comparing if i have an overlapping interval i can keep the tmp val. Else i can update it with the current one.
Each time i'm gonna check if the prev[END] > current[START] i can increase the counter. else if i can update the tmp interval.


time: O(nlogn) we are going to sort the input so it's O(nlogn) in addition we are going to run through the input once.

space: O(n) the sorting methode need is going to need the input space to sort.

*/

private final static int START = 0;
private final static int END = 1;

/*
[[1,2][1,4][2,4][4,6]]
             ^
 1-----4
 1--2
    2--4

[[1,110][1,20][20,25][25,30]]
                       ^
 1-------------------------------------....110
 1-------------20
               20------25
                       25-------30

*/

public int eraseOverlapIntervals(int[][] intervals) {

	Arrays.sort(intervals, (a, b) -> Integer.compare(a[END], b[END]));
	
	int nbOverlapping = 0;
	
	int prevStart= intervals[0][START];
	int prevEnd= intervals[0][END];
	
	for(int i = 1; i < intervals.length; i++) {
		int currentStart= intervals[i][START];
		int currentEnd= intervals[i][END];
		if(prevEnd > currentStart) {
			nbOverlapping++;
		} else {
			prevStart = currentStart;
			prevEnd = currentEnd;
		}
	}

	return nbOverlapping;
}
}













