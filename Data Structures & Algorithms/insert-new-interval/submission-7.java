class Solution {

/*

I think we could use a approach by brute force, and maybe use recursivity giving us somthing exponential in terme of complexity. But i'm thinking of a better choice with an iterative approach.

I'm thinking of running through the input array. each time i'm gonna handle 3 stats. if the current intervall is infererior than the new one, if it's Superior, or if there a kinda collision and we have to merge them.

[1,2],[3,5],[9,10],[11,15] [6,7]



time: O(n) where n is the length of the input, we are going to run through each other values once.

space: O(1) we are going to use only primitive variable.


*/

private final static int START = 0;
private final static int END = 1;


/*

[1,2],[3,5],[9,10],[11,15] n= [6,7]

[1,2],[3,5],[9,10],[11,15] n= [1,6]
                    
[[1,3],[4,6]]  n= [1,5]
        ^

[]


isNewInterInserted=true

*/

public int[][] insert(int[][] intervals, int[] newInterval) {
    
	List<int[]> result = new ArrayList<>();

	int startNewInter = newInterval[START];
	int endNewInter = newInterval[END];

	boolean isNewInterInserted = false;

	for(int[] interval : intervals) {
		int startInter = interval[START];
		int endInter = interval[END];
		

		if(startNewInter > endInter || isNewInterInserted == true) {
			result.add(interval);
		} else if(endNewInter < startInter) {
			result.add(new int[] {startNewInter, endNewInter});
			result.add(interval);
			isNewInterInserted = true;
		} else {
			startNewInter = Math.min(startNewInter, startInter);
			endNewInter = Math.max(endNewInter, endInter);
		}

	}

	if(isNewInterInserted == false) {
		result.add(new int[] {startNewInter, endNewInter});
	}

	return result.toArray(new int[result.size()][]);
}
}










