class Solution {

/*

I'm thinking of doing it with iterative approach. I'm pretty sure we can do it with brute force approach and recursivity. But i'm thinking of an easy way to do it.

First we are going to run through all the intervals.
And each time we are going to keep the previous and compare it to the second. If they have any values in common we have to merge them.


[1,3],[6,7] [1,5]
       ^
start=1
end=3

So each time we compare if the previous intervalle previous[1]  < current[0] || previous[0] > current[1] we can add it to the list of intervall. Else we have to merge them.

One thing that trigger me, it's if the intervales are not sorted.

If we Don't take in consideration the fact that its not sorted.

time: O(n) we run once on all the input's values.
space: Aside the return list, we are not going to use extra non primitive variable. so it's O(1)

I'm thinking of an option if the input can not be parsed.

I' could run through all the values, and defined if it was a begining or a end of an intervall. And add them to an heap.
After that run through each element of the heap, and with a stack try to generate the new intervalle. The time complexity would be O(n) we would have to run through each values once and store all of them in a heap of size n and a stack in worst case of size n too. So it would be space O(n) 


// after your advises
Quel est le coût d'insertion et d'extraction dans une structure d'arbre binaire comme la Heap ? => It would be time nlogn to insert element in heap and log n to get acces of one of them


If we need to sort the array first the time complexity would be O(nlogn) where n is the nb of the intervals

*/

private final static int START = 0;
private final static int END = 1;


/*

[6,7][1,3][1,5]

[1,2][1,5][6,7][7,9]
               ^

startPrevInter=6
endPrevInter=9

[[1,5],[]]

*/

public int[][] merge(int[][] intervals) {
	Arrays.sort(intervals, (a,b) -> Integer.compare(a[START], b[START]));
	
	List<int[]> result = new ArrayList<>();
	int startPrevInter = intervals[0][START];
	int endPrevInter = intervals[0][END];

	for(int i = 1; i < intervals.length; i++) {
		int startCurInter = intervals[i][START];
		int endCurInter = intervals[i][END];

		if(endPrevInter < startCurInter) {
			result.add(new int[] {startPrevInter, endPrevInter});
			startPrevInter = startCurInter;
			endPrevInter = endCurInter;
		} else {
			startPrevInter = Math.min(startPrevInter, startCurInter);
			endPrevInter = Math.max(endPrevInter, endCurInter);
		}
		
	}

	
	result.add(new int[] {startPrevInter, endPrevInter});


	return result.toArray(new int[result.size()][]);    
}
}





