class Solution {


public int climbStairs(int n) {
	if(n <= 3) {
		return n;
	}

	int nMinus2 = 1;
	int nMinus1 = 2; 
	int current = 0;

	for(int i = 3; i <= n; i++) {
		current = nMinus2 + nMinus1;
		
		nMinus2 = nMinus1;
		nMinus1 = current;
		
	}
	return current;
}



}
