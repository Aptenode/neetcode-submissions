class Solution {

/*
I'm thinking of using DP with the Top down approach. I'm going to create a decision tree, and use a cache to compute each node once. I have to run through the string with a pointer. each time i have to think of is the char behind the index is a O i stop the process. if index and index + 1 are in the range 10 26 i'm going to continue by call recursively the fonction and increasing the index by 2. else i increase the pointer two one.


time: O(n) where n is the length of the string. we are running through each node once, because of the memoizing cache.
space: O(n) where n is the length of the string, we are going to store in the memoizing cache all the char. In addition we are going to have in the call stack due to recursive call, n call in worst case if we are able to go head to one each time.

*/


public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	}

	int[] dp = new int[s.length() + 1];

	dp[0] = 1;
	dp[1] = 1;


	for(int i = 2; i <= s.length(); i++) {
		int counter = 0;
		int num = Integer.valueOf(s.substring(i - 2, i));
		if(num >= 10 && num <= 26) {
			counter += dp[i - 2];
		}
		if(s.charAt(i - 1) != '0') {
			counter += dp[i - 1];
		}
		dp[i] = counter;
	}

	return dp[s.length()];
}




/*
1213

                        /           \
                       1            12
                    /    \        /    \
                   2     21      1      13
                 /  \   /       /         
                1   13 3       3 
               /
              3

        1  2  1  3
        ^
        0  1  2  3

  dp = -1 -1  1  1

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
			result = this.dfs(s, index + 2, cache);
		}
	}

	result += this.dfs(s, index + 1, cache);

	cache[index] = result;

	return result;

}
}



















