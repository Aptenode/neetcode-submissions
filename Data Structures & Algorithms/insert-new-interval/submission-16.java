class Solution {

/*

I'm thinking of interval and the fact that it's sorted by start value meaning i'm going to compare the previous end value with the current start value.

 [[1,3],[4,6]], newInterval = [2,5]


 1---3
       4--6
    2---5

I have 3 states to handle.
First if the current one inverval is inferrior to the new one. because current[END] < new[START]
Second if the current interval is after the new one new[END] < current[START]
And last but not least, when we have an overlapping interval.

time: O(n) we are running through input once.
space: O(1) we are going to use only primitive variable.

*/

private final static int START = 0;
private final static int END = 1;

/*

 [[1,3],[4,6]], newInterval = [2,5]


 1---3
       4--6
    2---5


 [[1,3],[4,6]], newInterval = [2,5]
 [[5,6]][11,12]], newInterval = [1,3]

prevS 2
prevE 5
*/

public int[][] insert(int[][] intervals, int[] newInterval) {
	
	List<int[]> result = new ArrayList<>();
    
	int newStart = newInterval[START];
	int newEnd = newInterval[END];
	
	for(int[] interval: intervals) {
		int currentStart = interval[START];
		int currentEnd = interval[END];

		if(currentEnd < newStart || newInterval == null) {
			result.add(new int[] {currentStart, currentEnd});
		} else if(newEnd < currentStart) {
			result.add(new int[] {newStart, newEnd});
			result.add(new int[] {currentStart, currentEnd});
			newInterval = null;
		} else {
			newStart = Math.min(currentStart, newStart);
			newEnd = Math.max(currentEnd, newEnd);
		}
	}

	if(newInterval != null) {
		result.add(new int[] {newStart, newEnd});
	}



	return result.toArray(new int[result.size()][]);
}
}
