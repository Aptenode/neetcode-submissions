class Solution {

/*
I'm thinking instantly of using an backtracking algorithm, so meaning, i'm going to create a tree a combinasion, with a subset.
And so i'm going to each time, choose to keep the current number at the specific index and do the sum with itself, or i'm choosing to go head.

time: O(2^t/n), where t is the target value and n the smallest value of the input, and so in worst case, i'm going to recursively construct the decision tree 
space: O(t), the height of the tree is the target divided by the smallest value of the input. It's going to be the size of the target in the callstack.


2,5,6,9
                      
                      /\
                     2  5    
                  / \
                2,2 2,5
               /\
         2,2,2  
*/


public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	this.dfs(nums, target, 0,  0, result, subset);	

	return result;	
}


/*


2,5,6,9  t=7
  ^
0 1 2 3
res[[]]
subset[2,5]    
sum=8               
                      /\
                     2  5    
                  / \
                2,2 2,5
               /\
         2,2,2  

*/

private void dfs(int[] nums, int target, int index, int sum, List<List<Integer>> result, List<Integer> subset) {
	if(sum == target) {
		result.add(new ArrayList<>(subset));
		return;
	}

	if(index >= nums.length || sum > target) {
		return;
	}

	int current = nums[index];
	subset.add(current);
	
	this.dfs(nums, target, index, sum + current, result, subset);

	subset.remove(subset.size() - 1);

	this.dfs(nums, target, index + 1, sum, result, subset);
}


}