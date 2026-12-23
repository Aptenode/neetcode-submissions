class Solution {

/*

[1,2],[3,5],[6,7]
             ^
[[1,2], ]

1--2
    3--5
       6--7
time : O(nlogn)
space: O(n) due to sort it's going to need an tmp array in the JVM
*/

private final int START = 0;
private final int END = 1;


/*

[1,4],[3,5],[6,7] [8,9] 
             ^
prevS=6
prevE=7
[1,5]
*/

public int[][] merge(int[][] intervals) {
	List<int[]> result = new ArrayList<>();
	Arrays.sort(intervals, (a,b) -> Integer.compare(a[START], b[START]));

	int previousStart = intervals[0][START];
	int previousEnd = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int currentStart = intervals[i][START];
		int currentEnd = intervals[i][END];

		if(previousEnd < currentStart) {
			result.add(new int[] {previousStart, previousEnd});
			previousStart = currentStart;
			previousEnd = currentEnd;
			
		} else {
			previousEnd = Math.max(previousEnd, currentEnd);
		}
	}
	result.add(new int[] {previousStart, previousEnd});

	return result.toArray(new int[result.size()][]);
}
}
