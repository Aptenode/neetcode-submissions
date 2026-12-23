class Solution {

/*
I'm thinking of using an iterative approach. First sorting intervals. after that comparing each intervall, so the previous with the current until we reach the end.
I'm gonna each time check taht the previsous end is < that the current start. If not i'm gonna have to merge them.

time: O(nlogn) because of the sorting  n is the length of the array.
space: O(n) we are going to use only primitive variable, but the sorting method is going to create an additionnal array in the JVM.


*/


private final static int START = 0; 
private final static int END = 1;


/*

  [1,3][1,5][6,7][8,9]
                       ^
startPrev=8
endPrev=9

[1,5][6,7]
*/

public int[][] merge(int[][] intervals) {
	Arrays.sort(intervals, (a, b) -> Integer.compare(a[START], b[START]));

	List<int[]> result = new ArrayList<>();
	
	int startPrev = intervals[0][START];
	int endPrev = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int startCurr = intervals[i][START];
		int endCurr = intervals[i][END];
		
		if(endPrev < startCurr) {
			result.add(new int[] {startPrev, endPrev});
			startPrev = startCurr;
			endPrev = endCurr;
		} else {
			startPrev = Math.min(startPrev, startCurr);
			endPrev = Math.max(endPrev, endCurr);		
		}
	}

	result.add(new int[] {startPrev, endPrev});


	return result.toArray(new int[result.size()][]);
}
}