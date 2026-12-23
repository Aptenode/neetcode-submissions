class Solution {

/*

I'm thinking of using an top down approach, by doing i'm going to recursively générate the decision tree. In addition i'm gonna use an memoizing cache to avoid to compute two time the same node.
In details, i'm going to use 2 index. if the value behind the first index is == '0' i'm gonna return 0;, if index + 1 < str.length(), i'm gonna check if the number >= 10 && number <= 26. if it the case, i'm gonna move index + 2.
And so if it's not i'm gonna move index + 1.


time: O(n), where n is the length of the string. I'm gonna run through it once because of the memoizing cache.
space: O(n), i'm gonna store each node in the cache, and because of the recursivity, in worst case, i'm gonna have n call in the call stack, if we move to +1 in the string each time


*/

public int numDecodings(String s) {
	if(s.length() == 1 && s.charAt(0) != '0') {
		return 1;
	} 


	int[] cache = new int[s.length()];
	
	Arrays.fill(cache, -1);

   	return this.dfs(s, 0, cache);
}


/*

     "1213"
      1  2  1  3
      1     
      0  1  2  3  4
   c= 5  3  2  1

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
			result += this.dfs(s, index + 2, cache);
		}
	}

	result += this.dfs(s, index + 1, cache);

	cache[index] = result;

	return result;
}

}
