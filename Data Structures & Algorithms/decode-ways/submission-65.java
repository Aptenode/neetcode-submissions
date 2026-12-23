class Solution {

/*

I'm thinking of dynamic programming, and so I can use a Top Down approach. 


        1214


                        /       \
                       1        12
                     /  \     /    \
                    2    21  1      14
                  /  \   /  /           
                 1   14  4 4
                /
               4

We have to use memoizing cache for optimisation, meaning that we are going to compute only one time each node. And so reduce space complexity from O(2^n) to O(n).

The algorithm, it's to run through the string recursively with an index, and each time i have to thinking if index + 1 is still < s.length(), and if the number is between 10 and 26 i can move index + 2. if the value behind index is == '0' is stop the process/path.
At the end i go forward of one, index + 1.
And so the stop condition of my array is to return 1 if index == s.length(). Meaning we reach the end, it's a valid path.

time: O(n), where n is the length of the input, that we are going to process/compute once.
space: O(n), where n is the height of the tree, and so the number of call in the call stack. We reduce withe memoising cache the call stack usage. Avoiding potential Stack Overflow error.
*/

public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	} else if(s.length() == 1) {
		return 1;
	}

	int nMinus2 = 1;
	int nMinus1 = 1;
	int current = 0;

	for(int index = 2; index <= s.length(); index++) {
		current = 0;
	
		int num = Integer.parseInt(s.substring(index - 2, index));
		if(num >= 10 && num <= 26) {
			current += nMinus2;
		}
		if(s.charAt(index - 1) != '0') {
			current += nMinus1;
		}
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return current;
}


/*
     1  2  1  4
     1  2
     0  1  2  3

   [ 5  3  2  1
result=2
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









