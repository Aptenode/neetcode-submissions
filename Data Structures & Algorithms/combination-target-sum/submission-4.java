class Solution {
public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	this.combinationSumDfs(nums, 0, target, 0, result, subset);
	
	return result;
}



private void combinationSumDfs(int[] nums, int index, int target, int sum, List<List<Integer>> result, List<Integer> subset) {
	if (index >= nums.length || sum > target) {
		return;
	}


	if (sum == target) {
		result.add(new ArrayList<>(subset));
		return;
	}

	int number = nums[index];
	subset.add(number);
	this.combinationSumDfs(nums, index, target, sum + number, result, subset);
	subset.remove(subset.size() - 1);
	

	this.combinationSumDfs(nums, index + 1, target, sum, result, subset);

}

}
