class Solution {

/*
time: O(n)
space: O(1)

[[1,3],[4,6]], newInterval = [1,6]
         i
   0     1

current=

result=[[1,3][5,9][10,11]]
*/


private final int START = 0;
private final int END = 1;

public int[][] insert(int[][] intervals, int[] newInterval) {
	List<int[]> result = new ArrayList<>();
	
	for(int i = 0; i < intervals.length; i++) {
		int currentStart = intervals[i][START];
		int currentEnd = intervals[i][END];

		if(newInterval == null || currentEnd < newInterval[START]) {
			result.add(new int[] {currentStart, currentEnd});
		} else if(newInterval[END] < currentStart) {
			result.add(new int[] {newInterval[START], newInterval[END]});
			result.add(new int[] {currentStart, currentEnd});
			newInterval = null;
		} else {
			newInterval[START] = Math.min(currentStart, newInterval[START]);
			newInterval[END] = Math.max(currentEnd, newInterval[END]);
		}
		
	}

	if(newInterval != null) {
		result.add(new int[] {newInterval[START], newInterval[END]});
	}
	
	return result.toArray(new int[result.size()][]);
}
}
