class Solution {

/*

I'm thinking of intervals, and first i'm gonna need to sort the input by start value. I'm become logique because if we have overlapping intervall at the begining i want to merged them quickly before passing to a highest start value:



[1,2],[1,100],[3,5],,[6,7]



I'm gonna with a temporaries var, store the first interval, with a main loop i'm gonna start at index 1 of the intervalls.
Each time I'm gonna check of the prevEnd < current[START] to insert the previous intervall and update it with the current val.
if an overlapp is detected, I'm gonna update the temporary variable with the current val.


time: O(n) we are going to run through input once.
space: O(1) for the auxiliary space we are going to use only primitive variable, but for the total space we are going to use an List<int[]> that is going to cost in worst case n the length of the input

*/

private final static int START = 0;
private final static int END = 1;


/*

[1,3],[1,5],[6,7][8,9]
                  ^
*/

public int[][] merge(int[][] intervals) {
	
	Arrays.sort(intervals, (a, b) -> Integer.compare(a[START], b[START]));


	List<int[]> result = new ArrayList<>();
 
	int prevStart = intervals[0][START];
	int prevEnd = intervals[0][END];
	
	for(int i = 1; i < intervals.length; i++) {
		int currentStart = intervals[i][START];
		int currentEnd = intervals[i][END];
	
		if(prevEnd < currentStart) {
			result.add(new int[] {prevStart, prevEnd});
			prevStart = currentStart;
			prevEnd = currentEnd;
		} else {
			prevStart = Math.min(prevStart, currentStart);
			prevEnd = Math.max(prevEnd, currentEnd);
		}
	}

	result.add(new int[] {prevStart, prevEnd});

	return result.toArray(new int[result.size()][]);
}
}




