class Solution {


/*

I have to first think of handling the problematic to the adjacent house and so the cirular list. I'm thinking of spliting the list, in two list, the first without the first value and the second without the last. With that we avoid a complexe pointer manipulation


[2,9,8,3,6]
1.[2,9,8,3]
2.[9,8,3,6]

[2,9,8,3]
       ^
                                           3
                                         /     \
                                     -2(9)   -1(8)
                                      /   \    /    \
                                 -2(x)  -1(x)-2(10) -1(9)         

I'm thinking of resolving the challenge with a Top Down approache and memoising cache to avoid to compute two time a node. It would be in terme of complexity time O(n), space O(n), but we are going to sollicitate the call stack. We can do it iteratively by using a Bottom Up approach and a memoising cache, It would be in terme of complexity time O(n), space O(n) still, but we avoid sollicitate the callstack.
So the optimized approach would be to use Bottom up approach but with only primitive value.

 



time: O(n) where n is the number of élement of the array, we arre to run through it each once.
space: O(1) only using primtivie value so it's not linear but fix

*/

public int rob(int[] nums) {
	if(nums.length == 1) {
		return nums[0];
	} else if (nums.length == 2) {
		return Math.max(nums[0], nums[1]);
	}

	int rob1 = this.robNeighborhood(nums, 0, nums.length - 1);
	int rob2 = this.robNeighborhood(nums, 1, nums.length);


	return Math.max(rob1, rob2);
}

/*

[2,9,8,3]
start=1
end=5
 
[2,9,8,3,6]
   ^
 0 1 2 3 4
nMinus2=10
nMinus1=12
current=12
*/

private int robNeighborhood(int[] nums, int start, int end) {
	int nMinus2 = nums[start];
	int nMinus1 = Math.max(nums[start], nums[start + 1]);
	int current = nMinus1;

	for(int i = start + 2; i < end; i++) {
		current = Math.max(nMinus1, nMinus2 + nums[i]);
		nMinus2 = nMinus1;
		nMinus1 = current;
	}

	return current;

}


}





























