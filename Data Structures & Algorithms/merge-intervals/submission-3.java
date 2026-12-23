class Solution {

/*

I'm thinking of using an iterative approach. I'm thinking of first sort the input array.
And after that run running through the sorted input once. Each time i'm gonna use tmp variable to compare the previous intervall with the current.

And so if needed i just need to merge them.

time: O(nlogn) we are going to use Sort methode that work on nlogn . Aside we are going to run through all the input once.
space: O(n) If we speak about auxiliary space without the result array to return it's going to be O(n) because the sort methode is going to store n element in an array in the JVM

*/


private final static int START = 0;
private final static int END = 1;


/*

[1,2],[5,6],[6,7][8,9]
             ^
startPrevInter=5
endPrevInter=6

[1,2]


*/

public int[][] merge(int[][] intervals) {
	List<int[]> result = new ArrayList<>();
	Arrays.sort(intervals, (previous, current) -> Integer.compare(previous[START], current[START]));

	int startPrevInter = intervals[0][START];
	int endPrevInter = intervals[0][END];


	for(int i = 1; i < intervals.length; i++) {
		int startCurrInter = intervals[i][START];
		int endCurrInter = intervals[i][END];

		
		if(endPrevInter < startCurrInter) {
			result.add(new int[] {startPrevInter, endPrevInter});
			startPrevInter = startCurrInter;
			endPrevInter = endCurrInter;
		} else {
			startPrevInter = Math.min(startPrevInter, startCurrInter);
			endPrevInter = Math.max(endPrevInter, endCurrInter);
		}
		
	}

	result.add(new int[] {startPrevInter, endPrevInter});

	return result.toArray(new int[result.size()][]);
}
}
