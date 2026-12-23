class Solution {

/*

time: O(n)
space: O(1)

 n=5
 
 1 2 3 4 5
   ^
 0 1 2 3 4

nMinus2=5
nMinus1=8
*/

public int climbStairs(int n) {
    	if(n == 1) {
		return 1;
	}

	int nMinus2 = 1;
	int nMinus1 = 2;

	for(int i = 2; i < n; i++) {
		int current = nMinus2 + nMinus1;
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return nMinus1;
}
}
