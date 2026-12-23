class Solution {

/*

I'm thinking of handling it iteratively.

Lets try an approach with a Set

   [1,3],[4,6]  new [2,5]
                     b e
set=[1,2,3,4,5,6]
     b b e b e e

[1,2],[3,5],[9,10]  [6,7]

set[1,2,3,5,6,7,9,10]
    b e b e b e b e

So by using a set we can know if we are between couples of intervalle. But we Don't know if we are Inside one or outside two.

Maybe if we use a Map<Integer, Boolean> we can for each interval register each value and say if it's begin value of the intervalle or end of it. By doing that with the same logic, when we insert our new value, we know if the previous value is the end of the previous intervall  and the next the begining of a new one.
And we can add our new intervall in the map setting with the boolean for begining and end of the intervall to.
At the end we would have to run through the map and check for the first begining and the next first close intervalle to return the correct one.

The problement is the order so instead of using a Map maybe i can use a Deque<Integer[]> to keep the order and add for each array int[0] = value  int[1]= begining or end 

We have to use a logic maybe with a stack to defined new interval
If we first meet a 'b' at int[1] we are looking for instantly an 'e' if we again cross the path a 'b' we are looking for to 'e' before validate the intervalle. And so until the end.

time: O(n+m) where n is the length of the intervales, and m the length of the new interval. We are going to run through all intervall once to add it to the deck and once to the new intervalle to add it to the deck to. After that we to run once through the deck to define the new intervalle.

space: O(n+m) we are going to store all the input in a deck of the size of the input.

// after speaking with you:


[1,2],[3,5],[9,10]  [6,7]
  ok    ok    ok

[1,3],[4,6],[9,10]  new [2,5]
  ko    ko    ok


I think i just need to run through all intervalls and check if they are inferrior to my current one, Superior, or mixed.
So if it's mixed, i'm gonna merged them and so take the smallest value of them so the begining of the intervall and the heighest so the end.
So using a deque can help us to do it in O(n) time.

First if the current interval is < to the new interval we add it by the last.
if the current interval as a begining value and end value Inside the current intervalle we just need to merge them and add them to the deck. If the begining value of the new intervalle is bettewen the begining and the end of the current intervalle but the end value of the new intervalle is Superior to the current one we can merge and set the end of the merge intervalle with the end of the new one. If after that the next current intervalle is Superior we just add it at the last of the deck. Else we have to merge the two last interval.


*/


/*


[1,2],[3,5],[9,10][11,12]  [6,7]
  ok    ok    ok    ok

[[1,2],[3,5],[6,7],[9,10]]

[1,3],[4,6],[9,10]  new [1,6]
  ko    ko    ok

[]

*/

public int[][] insert(int[][] intervals, int[] newInterval) {
	List<int[]> result = new ArrayList<>();

	int startNewInterval = newInterval[0];
	int endNewInterval = newInterval[1];
	boolean insert = true;

	for(int[] interval: intervals) {
		int startInterval = interval[0];
		int endInterval = interval[1];

		if(startInterval < startNewInterval && endInterval < startNewInterval) {
			result.add(interval);
		} else if(endNewInterval < startInterval &&  endNewInterval < endInterval) {
			if(insert == true) {
				result.add(new int[] {startNewInterval, endNewInterval});
				insert = false;
			}		
			result.add(interval);
		} else {
			startNewInterval = Math.min(startNewInterval, startInterval);
			endNewInterval = Math.max(endNewInterval, endInterval);
		}

	}

	if(insert == true) {
		result.add(new int[] {startNewInterval, endNewInterval});
	}

	return result.toArray(new int[result.size()][]);
}



}

























