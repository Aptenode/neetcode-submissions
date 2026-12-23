class Solution {

/*
I'm thinking of an approach Top Dow, so using a decision tree i'm going to try to generate all the possibilities, at the end the number of leaves are the number of possibilities. To avoid to compute two time a node, i'm gonna use a memoizing cache

                      1213
                      0123
                                        
                                        /      \
                                       1        12
                                      / \       / \
                                     2   21    1  13
                                   / \   \    /    
                                  1  13   3   3
                                 /
                                3


time: O(n) where n is the number of element in the input. If i didn't use an memoizing cache we could have got somthing in 2^n
space: O(n) with the cache we are going to store all the node.
*/

public int numDecodings(String s) {
	int[] cache = new int[s.length()];
	Arrays.fill(cache, -1);
	return this.dfs(s, 0,cache);
}

/*
 1 2 1 3
   ^
 0 1 2 3
[       ]
res=2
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
		int num = Integer.valueOf(s.substring(index, index + 2));
		if(num >= 10 && num <= 26) {
			res += this.dfs(s, index + 2, cache);
		}
	}

	res += this.dfs(s, index + 1, cache);
	cache[index] = res;

	return res;
}


}









