class Solution {

/*

I'm thinking of running through intervals input, and each time check 3 states. If current interval is smaller, taller or overlapping the new interval.
With a main loop I'm gonna run through the input, and compare the current end value with the new start new.
so  current[END] < new[START] = add current.
Or new[END] <  current[START] = add new.

And at the end add le last current.

[1,2],[3,5],[9,10] n=[6,7]
             ^

[1,2][3,5]

[1,3],[4,6]] n= [1,5]
        ^
I'm gonna use  temporaries variable to absorb the merge intervalls.
And so for the last state if there is any overlapping detected, i'm gonna update the temporaries variable.


time: O(n) we are going to run through input intervall once.
space: O(1) we are not going to need any additionnal space. We are using only primitive values.


*/

private final static int START = 0;
private final static int END = 1;

/*

[1,2],[3,5],[9,10][11,12] n=[6,7]
  ^


[1,3],[4,6]][9,10] n= [1,6]
             
*/

public int[][] insert(int[][] intervals, int[] newInterval) {
	List<int[]> result = new ArrayList<>();

	int prevStart = newInterval[START];
	int prevEnd = newInterval[END];

	for(int[] current: intervals) {
		if(current[END] < prevStart || newInterval == null) {
			result.add(new int[] {current[START], current[END]});
		} else if (prevEnd < current[START]) {
			result.add(new int[] {prevStart, prevEnd});
			result.add(new int[] {current[START], current[END]});
			newInterval = null;
		} else {
			prevStart = Math.min(prevStart, current[START]);
			prevEnd = Math.max(prevEnd, current[END]);
		}
	}

	if(newInterval != null) {
		result.add(new int[] {prevStart, prevEnd});
	}	

	return result.toArray(new int[result.size()][]);
}
}
