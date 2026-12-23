class Solution {
/*

Now I have to think of another way. I pretty sure i can do it iteratively, still with a cache to store the computing.
For each cell i'm going to think of if the current cell and the previous are between 10 and 26 I addition 1 + the value behind the cache. if the only on value behind the index is conform so not a 0, i'm gonna increase the cache with the cache value at the index - 1.



*/

/*
1213

	    1  2  1  3
              ^
  dp=   1  1    
        0  1  2  3  4


*/

public int numDecodings(String s) {
	if(s.length() == 1 && s.charAt(0) != '0') {
		return 1;
	}
	if(s.charAt(0) == '0') {
		return 0;
	}

	int[] dp = new int[s.length() + 1];
    dp[0] = 1;
	dp[1] = 1;

	for(int i = 2; i <= s.length(); i++) {
		if(s.charAt(i - 1) != '0') {
			dp[i]+= dp[i - 1];
		}
		int num = Integer.valueOf(s.substring(i - 2, i));
		if(num >= 10 && num <= 26) {
			dp[i] += dp[i - 2];
		}
	}

	return dp[s.length()];
}

}






