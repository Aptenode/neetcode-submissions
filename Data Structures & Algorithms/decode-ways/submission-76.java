class Solution {

/*

The first way that I think is DP and using recursivity, and so i gonna use Top down approache.

I'm gonna run through the string with an index. Until I reach the end of the string.
Each time I check if the current char behind the index, is equal to '0', if it is I invalid the path.
Else i'm gonna check if the chars behind index and index + 1 are valide and so between 10 and 26. If it is i continue the path by move the index to index + 2.
After I continue discover the string by move from index to index + 1.
At the end i return the sum between the two path.

In terme of time complexity it's going to be O(2^n) we are going to have each time 2 choice, and in worst case to repeat the choice n time where n is the length of the string.
But we are going to compute several times the same node.

To reduce the complexity to O(n) we can use an memoizing cache.

Each time we compute a value we store the result in the array at the index of the current index.

time: O(n)
space: O(n) we are going to have a cache of the size of the string, in addition we are going to have n call in the call stack due to recursivity.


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
           5  3  2  1
           0  1  2  3
           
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






















