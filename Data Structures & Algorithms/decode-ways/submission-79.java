class Solution {

public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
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



}






















