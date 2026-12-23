class Solution {

/*
I'm thinking of running through the array after it has been sorted.
And each time compare the current one interval with the previous, find i there is any overlapping. if there is i want to keep the smallest interval as previous and continue running through the input. At the end i juste need to do the substraction of the number of interval i get and what i got in the input. input.size() - current.size()= result;

         [1,2],[1,4],[2,3],[3,4][4,5][3,5]


time: O(nlogn) we need to first sort intervals, and after that run once on each interval.
space: O(n) i'm gonna store the non overlaping interval. In addition the sorting methode is going to create an array of size n in the JVM.

*/

private final static int START = 0;
private final static int END = 1;



/*

      [1,2],[1,4],[2,3],[3,4][3,5][4,5]
      [1,2],1,4][2,4]
                  ^
        0     1     2     3    4    5
nbOverlapping=2
*/
public int eraseOverlapIntervals(int[][] intervals) {
	Arrays.sort(intervals, (a, b) -> Integer.compare(a[END], b[END]));

	int startPrevInter = intervals[0][START];
	int endPrevInter = intervals[0][END];

	int nbOverlapping = 0;

	for(int i = 1; i < intervals.length; i++) {
		int startCurrInter = intervals[i][START];
		int endCurrInter = intervals[i][END];	

		if(endPrevInter > startCurrInter) {
			nbOverlapping++;
			continue;
		}
		startPrevInter = startCurrInter;
		endPrevInter = endCurrInter;
	
	}
	
	return nbOverlapping;
}
}
