class Solution {

/*     
    time: O(t*n^(t/n)
    space: O(t/n)

2,5,9 target=9
^

["2","2","2"]

           /  \
          225          
          

*/

public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	
	dfs(nums, target, 0, new ArrayList<>(), result);

	return result;
}


/*
1,2,3 target=3
    ^
0 1 2

[]
[[1,1,1],[1,2],[3]]

           /  \
          225          
          
*/

private void dfs(int[] nums, int target, int index, List<Integer> subSet, List<List<Integer>> result) {
	if(target == 0) {
		result.add(new ArrayList<>(subSet));
		return;
	}

	for(int i = index; i < nums.length; i++) {
		int current = target - nums[i];
		if(current < 0) {
			continue;
		}

		subSet.add(nums[i]);
		dfs(nums, current, i, subSet, result);
		subSet.remove(subSet.size() - 1);		
	}
}
}
