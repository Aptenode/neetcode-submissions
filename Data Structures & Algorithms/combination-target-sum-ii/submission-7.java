class Solution {

/*     
    time: O(n*2^t/min(n))
    space: O(n)

    1,1,2     t=2
        ^

      
          /    \
         1      .
       /  \      \
      1    .      2
          
    
   [1,1]


*/

public List<List<Integer>> combinationSum2(int[] candidates, int target) {
	Arrays.sort(candidates);

	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	dfs(candidates, 0, target, subset, result);

	return result;
}

/*
    1,1,2     t=2
          ^
    0 1 2

      
          /    \
         1      .
       /  \      \
      1    .      2
          
subset=[2]
res=[[1,1],[2]]
*/

private void dfs(int[] candidates, int index, int targetRemaining, List<Integer> subset, List<List<Integer>> result) {
	if(targetRemaining == 0) {
		result.add(new ArrayList<>(subset));
		return;
	}
	if(targetRemaining < 0 || index == candidates.length) {
		return;
	}
	
	int currentValue = candidates[index];
	subset.add(currentValue);
	
	// INclude
	dfs(candidates, index + 1, targetRemaining - currentValue, subset, result);
	
	subset.remove(subset.size() - 1);
	
	//Exlude
	while(index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
		index++;
	}
	dfs(candidates, index + 1, targetRemaining, subset, result);
	
}


}
