class Solution {

/*

time: O(n)
space: O(n)


  1 
     ^
  0  1  2  3  4
  1  1  2  3  0


*/


public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	}

	int[] dp = new int[s.length() + 1];

	dp[0] = 1;
	dp[1] = 1;

	for(int i = 2; i <= s.length(); i++) {
		int num = Integer.parseInt(s.substring(i - 2, i));
		if(num >= 10 && num <= 26) {
			dp[i] += dp[i - 2];
		}
		if(s.charAt(i - 1) != '0') {
			dp[i] += dp[i - 1];
		}
	}

	return dp[s.length()];

}

}
