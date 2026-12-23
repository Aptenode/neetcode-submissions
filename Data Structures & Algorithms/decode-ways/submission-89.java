class Solution {

/*

I'm thinking of creating the decision tree and so to an recursive approach, with DP so top down.
We are going to run through the string with index, and each time got two path, try to move index to +1 and try to move index to +2.

When index is going to reach the end of the string, we can valide the path and return +1. So at the end of each node we can do the sum of the two possible path.

time: O(2^n) where n is the length of the string.
space: O(n) where n is the nb of call in the call stack because of the recursivity.

We can do better and avoid compute two time the same node.
And so we are going to use an memoizing cache reducing the time complexity to O(n) 

 
           1   2   1   1
           1

           5   3   2   1  
	 
           0   1   2   3  4

*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int numDecodings(String s) {
	int[] cache = new int[s.length()];

	return this.dfs(s, 0, cache);
}

private int dfs(String s, int index, int[] cache) {
	if(index == s.length()) {
		return VALIDE;
	}
	
	if(cache[index] != 0) {
		return cache[index];
	}

	if(s.charAt(index) == '0') {
		return INVALIDE;
	}

	int result = 0;

	if(index + 1 < s.length()) {
		int num = Integer.parseInt(s.substring(index, index + 2));
		if(num >= 10 && num <= 26) {
			result = this.dfs(s, index + 2, cache);
		}
	}
	
	result += this.dfs(s, index + 1, cache);


	cache[index] = result;

	return cache[index];
}

}






