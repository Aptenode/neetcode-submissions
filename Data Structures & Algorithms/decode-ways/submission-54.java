class Solution {

/*
I'm thinking of using a Top Down approach, so i'm gonna create the decision tree, and so for that i' have to use recursivity. I'm gonna run through my string with a pointer. Each time i'm checking if the value behind index is != '0'. After i'm checking if the the index + 1 is < s.length(). If it is i'm gonna get the number composed of two digit and check if it's between 10 and 26. If it is i'm gonna move the index to +2 for next call.
At the end i'm gonna move the index to + 1.
I'm gonna store the result of both recursion in a cache to avoid compute two time the same node. And i'm gonna return the value

                        1214
                         /          \
                        1           12
                     /      \     /    \     
                    2       21   1     14
                  /   \    /    /
                 1    14   4   4
                /
               4

time: O(n) where n is the length of string, i'm gonna run only onetime for each charactere.
space: O(n) we are going to store n node in a cache. Because of the memoizing cache we reduce the complexity from O(2^n) to O(n)

*/


public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	}

	int nMinus2 = 1;
	int nMinus1 = 1;
	int current = nMinus1;

	for(int i = 2; i <= s.length(); i++) {
		current = 0;
		int num = Integer.parseInt(s.substring(i - 2, i));
		if(num >= 10 && num <= 26) {
			current = nMinus2;
		}
		if(s.charAt(i - 1) != '0') {
			current += nMinus1;
		}
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return current;
}


/*

   1214
  
        1  2  1  4
        1  2     
	0  1  2  3  4
    dp= 3 -1  2  1 
result=3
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
		int num = Integer.parseInt(s.substring(index, index + 2));

		if(num >= 10 && num <= 26) {
			result = this.dfs(s, index + 2, cache);
		}
	}


	result += this.dfs(s, index + 1, cache);

	cache[index] = result;	

	return result;
}

}










