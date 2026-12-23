class Solution {

/*

I'm thinking of DP. So i'm gonna first do it with Top Down approach. I'm gonna create the decision tree with recursivity dfs. I'm gonna use a index and a memoising cache to avoid compute two time the same node. Each time i'm gonna check if the value behind the index != '0'. If it is i stop the process. After i'm gonna check if the index + 1 is still in the scope so < of input.length(). if its i'm gonna continue the process by checking if values behind index and index + 1 are between 10 and 26 . if it is i'm gonna continue the path and move index to + 2.
At the end i'm gonna continue the process and move the index + 1.

           1214

                     /        \
                    1         12
                 /    \     /    \
                2     21   1     14
              /   \    \  /
             1    14   4  4
            /
           4
time: O(n), where n is the length of the input. We are going to create the decision tree, but store in the memoizing cache the compute of node/index and so compute each node once.

space: O(n) we are going to have the size of the input in the memoizing cache. In addition we are going to have in the call stack the height of the tree, so the n call in worst case. So O(n) + O(n) => O(n)


*/

/*

  1214

       1  2  1  4
       1  2 
       0  1  2  3  4
cache= 5  3  2  1

*/

public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	} else if (s.length() == 1) {
		return 1;
	}
    
	int[] dp = new int[s.length() + 1];

	dp[0] = 1;
	dp[1] = 1;

	for(int index = 2; index <= s.length(); index++) {
		int counter = 0;
		int num = Integer.parseInt(s.substring(index - 2, index));
		if(num >= 10 && num <= 26) {
			counter = dp[index - 2];
		}
		if(s.charAt(index - 1) != '0') {
			counter += dp[index - 1];
		}
		dp[index] = counter;
	}

	return dp[s.length()];
}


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













