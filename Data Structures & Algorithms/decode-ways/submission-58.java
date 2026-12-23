class Solution {


/*

I'm thinking of dynamic programming, and so using first a Top down approach. I'm gonna generate the decision tree based on the Following logic. if the value behind the index is different of '0' i'm gonna move my index + 1 and continue to run recursively to the string, else i stop for this path. The other is if index + 1 < s.length, meaning i can check the two char behind index and index + 1, if the chars are between 10 and 26 i'm gonna go ahead of two, so do a index + 2.

With this algo, we are going to have in terme of complexity:

time: O(2^n) where n is the length of the string
space: O(n) where n is the length of the string corresponding of the number of call in the call stack


And so with this we can have an stackoverflow error due to call stack sollicitation.

To fix that we can use an memoizing cache and so, each time we compute a node (so in index in the string), we store all the adjacency possibilities, in our case the number of possibilities. 
We that we reduce the time complexity to O(n).


                 1214


                         /           \
                        1            12
                      /    \       /     \
                     2     21     1       14
                   /   \    \    /
                 1     14   4   4
               /
              4

*/


public int numDecodings(String s) {
	if(s.charAt(0) == '0')  {
		return 0;
	} else if (s.length() == 1) {
		return 1;
	}


	int nMinus2 = 1;
	int nMinus1 = 1;
	int current = 0;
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
      1   
      0  1  2  3  4

  dp=-5  3  2  1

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
	
	int res = 0;

	if(index + 1 < s.length()) {
		int num = Integer.parseInt(s.substring(index, index + 2));

		if(num >= 10 && num <= 26) {
			res = this.dfs(s, index + 2, cache);
		}
	}

	res += this.dfs(s, index + 1, cache);


	cache[index] = res;

	return res;
}



}



















