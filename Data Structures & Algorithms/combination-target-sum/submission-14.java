class Solution {
public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();
	


	this.dfs(nums, target, 0, 0, result, subset);
	
    return result;
}

    // [2]
        
    // []
		

	

private void dfs(int[] nums, int target, int sum, int index, List<List<Integer>> result, List<Integer> subset) {
	if (index == nums.length || sum > target) {
		return;
	}

	if (sum == target) {
		result.add(new ArrayList<>(subset));
        return;
	}


	int num = nums[index];
	subset.add(num);
	this.dfs(nums, target, sum + num, index, result, subset);
    subset.remove(subset.size() - 1);
	this.dfs(nums, target, sum, index + 1, result, subset);
}
}
