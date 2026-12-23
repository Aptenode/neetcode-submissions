class Solution {

/*
DP, first approach Top down with recursivity.
We are with a index moving through the string.
Each time two path, moving index + 1 or moving index + 2.
If index == '0' we invalid the path.
For each node at the end we return the sum of the two paths.

time: O(2^n), 
space: O(n) we are going to have the length of the string as height of the tree, as call in the call stack.

We can do better with memoizing cache to reduce time complexity to O(n), we are going to compute node once.

*/

private final static int VALIDE = 1;
private final static int INVALIDE = 0;

public int numDecodings(String s) {
	int[] cache = new int[s.length()];

	Arrays.fill(cache, -1);

	return this.dfs(s, 0, cache);
}


/*

       1  2  1  1
       ^
       0  1  2  3
 
       5  3  2  1

*/

private int dfs(String s, int index, int[] cache) {
	if(index == s.length()) {
		return VALIDE;
	}

	if(cache[index] != -1) {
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