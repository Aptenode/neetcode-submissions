class Solution {

/*

I'm thinking of basic approach. Because we have sorted input, i need to run through each intervals, and check if there are 3 states. first if the current interval < to the new one. Second if the current interval is > to the new one. And at the end if there a confict beetween current interval and the new one that need to be merged.
To check current interval < to the new one I just need to check if interval[END] < newInterval[START]
To check current interval > to the new one I just need to check if interval[START] > newInterval[END]

And so elst we have to store the min(interval[START],newInterval[START]) and max(interval[END],newInterval[END]).
and insert it when possible.

time: O(n) where n is the number of interval from the input. We are going to run through them once.

space: O(1) we need only primitive variable so need extra memory so it's fixe.


*/



private final static int START = 0;
private final static int END = 1;


/*

[[1,2],[3,5],[9,10],[11,12]], newInterval = [1,6]
    ^

*/

public int[][] insert(int[][] intervals, int[] newInterval) {
	List<int[]> result = new ArrayList<>();

	int startNewInter = newInterval[START];
	int endNewInter = newInterval[END];

	for(int[] interval: intervals) {
		int startCurrentInter= interval[START];
		int endCurrentInter = interval[END];

		if(endCurrentInter < startNewInter || newInterval == null) {
			result.add(new int[] {startCurrentInter, endCurrentInter});
		} else if(endNewInter < startCurrentInter) {
			result.add(new int[] {startNewInter, endNewInter});
			result.add(new int[] {startCurrentInter, endCurrentInter});
			newInterval = null;
		} else {
			startNewInter = Math.min(startNewInter, startCurrentInter);
			endNewInter = Math.max(endNewInter, endCurrentInter);

		}


	}

	if(newInterval != null) {
		result.add(new int[] {startNewInter, endNewInter});
	}

	return result.toArray(new int[result.size()][]);
}




}
