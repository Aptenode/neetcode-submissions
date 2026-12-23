class Solution {

public List<List<Integer>> subsets(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();
	
	this.dfs(nums, 0, result, subset);

	return result;	
}

// [1,2,3]

// 	1 - 0
// 		12 - 1
// 			123
// 			12
// 		1 - 1
// 			13
// 			1
// 	[]	2
// 			23
// 			2
// 		[]
// 			3
// 			[]


private void dfs(int[] nums, int index, List<List<Integer>> result,  List<Integer> subset) {
	if (index == nums.length) {
		result.add(new ArrayList<>(subset));
        return;
	}

	int number = nums[index];
	
	subset.add(number);
	this.dfs(nums, index + 1, result, subset);
	subset.remove(subset.size() - 1);

	this.dfs(nums, index + 1, result, subset);

}
}
