class Solution {

/*     
    time: O(n*2^t)
    space: O(n*t)

	1.sort the input O(nlogn)

	[1,1,2 t=3
           ^
                              
 subset
 result=[[]]


                     /     \
                    .       1
                   / \     / \ 
                  .   2   1   1,2
                   
*/

public List<List<Integer>> combinationSum2(int[] candidates, int target) {
	Arrays.sort(candidates);
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	dfs(candidates, 0, target, subset, result);

	return result;
}

/*
   1,1,2 t=3
       ^
   
   0 1 2 3

 subset=[2]
 result=[[1,2]]
*/

private void dfs(int[] candidates, int index, int target, List<Integer> subset, List<List<Integer>> result) {
	if(target == 0) {
		result.add(new ArrayList<>(subset));
		return;
	}

	if(target < 0 || index == candidates.length) {
		return;
	}
		

	subset.add(candidates[index]);

	//Include
	dfs(candidates, index + 1, target - candidates[index], subset, result);
	
	subset.remove(subset.size() - 1);
	
    while(index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
		index++;
	}
	//Exclude	
	dfs(candidates, index + 1, target, subset, result);

	
}
}
