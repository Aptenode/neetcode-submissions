class Solution {

/*

I'm thinking of the first approach, Top dow, through a decision tree we could defined all the possibilities that we have and choose the best one.

				1,1,3,3
                                      ^
                                   3
                                  / \
                                 -1  -2
                                / \   /                 
                               -1-2  -1                   
                               /                     
                              -1                    

If we Don't use a memoising cache we are going to compute two time the same possibilities for the same node and the time complexity would be O(2^n). To avoid that we can use a memoizing cache to store the compute of each node, by doing that we reduce the the time complexity to O(n). In terme of space it's O(n) corresponding of the height of the tree, and so the nb of call in the call stack.

We can think of another approach, Bottom Up, we can use a interative way with still a memoizing cache to find the best option. We this approche we iteratively run through our input and use a cache to store the compute, so the best options so far, so at the end we have the best option that we can return. It's the same complexity than with the previous approach, but we avoid callstack sollicitation (zero risk of stack overflow).


The best optimized approach is still Bottom up but without memoizing cache that cost O(n), we can use primitive buffer variable to store the compute during processing new options. Reducing the space complexity to O(1) so Something fix.

*/


/*

2,9,8,3,6
        ^
2
^
2,6
   ^
0 1 2 3 4
nMinus2=12
nMinus1=16
current=16
*/

public int rob(int[] nums) {	
	if(nums.length == 1) {
		return nums[0];
	}

	int nMinus2 = nums[0];
	int nMinus1 = Math.max(nums[0], nums[1]);
	int current = nMinus1;

	for(int i = 2; i < nums.length; i++) {
		current = Math.max(nMinus1, nums[i] + nMinus2);
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

    	return current;
}
}














