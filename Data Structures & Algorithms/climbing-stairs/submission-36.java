class Solution {


/*
  I'm thinking of create a decision tree, so tu use the approach top down, without a memoising cache we are going to compute several time the same node. So by using a memoising cache we can reduce the exponential complexity from O(2^n) to O(n) and have for the space O(n).
                                               
                                            4
                                         /     \
                                        -1      -2
                                    /     \    /     \
                                   -1                                     
                                 /                                    
                               -1                                                                     
                               /                                                                           
                              -1                                                                                                         
                                                                       
But there is a better approach it's to use the Bottom UP one, iteratively we are computing each node and by using an memoising cache we have the same complexity (time and space) but we avoid to sollicitate the call stack.

the last optimised approach is the Bottom Up with only primitive value, so it's reducing the space complexity to O(1), Something fix instead of linear.


time: O(n), where n is the number of possibilities to reach the input target.
space: O(1), using only primitive variable and interation process, it's fix

*/




/*

 5
1
2
3



*/

public int climbStairs(int n) {
	if(n < 4) {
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



















