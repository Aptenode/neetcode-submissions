class Solution {


/*

I'm thinking of using dynamic programming, with first a Top down approach, so i'm going to recursively generate a decision tree. And so with memoizing cache i'm going after computing a node to store the result in the cache. Avoiding two compute two time the same node. And so I'm thinking of running through my string with one pointer, and cheking, if it's a O i stop running for the current path, if index + 1 is still in the word length i'm going to check that the value behind index and index + 1 are in between 10 and 26, and so dépends on i'm going increase the index to 1 or 2. And so i'm running through my string recursively.

time: O(n) where n is the length of the input. I'm gonna run through each char one time.
space: O(n) where n is the number of node of the tree, corresponding of the number of call in the call stack. So n in worst case is the length of the string.


*/


/*

	1213
                  /       \
                 1        12
              /   \       /  \
             2     21    1    13
           /  \     \   /
          1   13     3 3
         /
        3


*/

public int numDecodings(String s) {
	int[] cache = new int[s.length()];

	Arrays.fill(cache, -1);

	return this.dfs(s, 0, cache);
}

/*
       1  2  1  3
                ^
       0  1  2  3

cach= -1  2 -1 -1

res=1
*/

private int dfs(String s, int index, int[] cache) {
	if(index == s.length()) {
		return 1;
	}

	if(s.charAt(index) == '0') {
		return 0;
	}

	if(cache[index] != -1) {
		return cache[index];
	}

	int result = 0;

	if(index + 1 < s.length()) {
		int num = Integer.valueOf(s.substring(index, index + 2));
		if(num >= 10 && num <= 26) {
			result += this.dfs(s, index + 2, cache);
		}
		
	}

	result += this.dfs(s, index + 1, cache);

	cache[index] = result;
	
	return result;

}

}






