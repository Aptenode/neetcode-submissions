class Solution {
public int numDecodings(String s) {
	if(s.charAt(0) == '0') {
		return 0;
	}

	int[] dp = new int[s.length() + 1];

	dp[0] = 1;
	dp[1] = 1;	

	for(int i = 2; i < s.length() + 1; i++) {
		int num = Integer.parseInt(s.substring(i - 2, i));

		int current = 0;
		if(num >= 10 && num <= 26) {
			current = dp[i - 2]; 	
		}

		if(s.charAt(i - 1) != '0') {
			current += dp[i - 1];
		}
		dp[i] = current;
	}

	return dp[s.length()];
}

}













