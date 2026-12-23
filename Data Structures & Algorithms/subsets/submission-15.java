class Solution {
public List<List<Integer>> subsets(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();
	this.dfs(nums, 0, result, subset);

	return result;
}

//[1,2,3]
// ^
//1
	// [1]
	// 	[1,2]
	// 		[1,2,3]
	// 	[1]
	// 		[1,3]
	// 		[1]
	// []
	// 	[2]
	// 		[2,3]
	// 		[2]
	// 	[]
	// 		[3]
	// 		[]
private void dfs(int[] nums, int index, List<List<Integer>> result, List<Integer> subset) {
	if (index == nums.length) {
		result.add(new ArrayList<>(subset));
		return;
	}

	int num = nums[index];
	subset.add(num);
	this.dfs(nums, index + 1, result, subset);
	subset.remove(subset.size() - 1);

	this.dfs(nums, index + 1, result, subset);
}
}
