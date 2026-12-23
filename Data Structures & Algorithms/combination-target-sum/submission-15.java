class Solution {


public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	this.dfs(nums, target, 0, 0, result, subset);

	return result;
}


// //2,5,6,9

// []   
// 	[2]2
// 		[2,2]2
// 		[2,5]5
				
// 	[]5





private void dfs(int[] nums, int target, int index, int sum, List<List<Integer>> result, List<Integer> subset) {
	if (sum > target || index >= nums.length) {
		return;
	}


	if (sum == target) {
		result.add(new ArrayList<>(subset));
		return;
	}

	
	int currentValue = nums[index];
	subset.add(currentValue);
	this.dfs(nums, target, index, sum + currentValue, result, subset);
	subset.remove(subset.size() - 1);
	this.dfs(nums, target, index + 1, sum, result, subset);


}


}