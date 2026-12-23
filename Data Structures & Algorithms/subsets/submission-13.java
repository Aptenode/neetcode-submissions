class Solution {

//time : O(n*2^n), where n corresponding of each value of my input.
//space: O(n+2^k), where n corresponding of each value of my input and k to the subset generated from my input


public List<List<Integer>> subsets(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	this.dfsBackTracking(nums, 0, result, subset);
	

	return result;
}

// 1 2 3
//     ^
// 0 1 2 // index = 3


// 1 
// 	-> [1] 2
// 		-> [1,2] 3
// 			-> [1,2,3]
// 			-> [1,2]
// 		-> [1] 3
// 			-> [1,3]
// 			-> [1]
// 	-> [] 2
// 		-> [2] 3
// 			-> [2,3]
// 			-> [2]
// 		-> []
// 			-> [3]
// 			-> []

//sub=() //res=([1,2,3],[1,2],[1,3],[1],[2,3],[2],[3],[])


private void dfsBackTracking(int[] nums, int index, List<List<Integer>> result, List<Integer> subset) {
	if (index >= nums.length) {
		result.add(new ArrayList<>(subset));
		return;
	}

	int number = nums[index];

	subset.add(number);

	this.dfsBackTracking(nums, index + 1, result, subset);
	subset.remove(subset.size() - 1);

	this.dfsBackTracking(nums, index + 1, result, subset);

}

}
