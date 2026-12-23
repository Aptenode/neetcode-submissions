class Solution {

/*     
    time: O(n*2^t/n)
    space: O(n)



*/

public List<List<Integer>> combinationSum2(int[] candidates, int target) {
	Arrays.sort(candidates);

	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();	
	
	dfs(candidates, 0, target, subset, result);
	
	return result;
}

/*

	[1,1,1,2], target = 3
               1
         0 1 2 3
[1]
[[1,1,1]]
*/

private void dfs(int[] candidates, int index, int targetRemaining, List<Integer> subset, List<List<Integer>> result) {
	if(targetRemaining == 0) {
		result.add(new ArrayList<>(subset));
		return;
	}

	if(targetRemaining < 0 || index == candidates.length) {
		return;
	}

	subset.add(candidates[index]);
	
	dfs(candidates, index + 1, targetRemaining - candidates[index], subset, result);
	
	subset.remove(subset.size() - 1);


	while(index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
		index++;	
	}

	dfs(candidates, index + 1, targetRemaining, subset, result);
}

}
