class Solution {

/*

5,2,1  t=3
    ^
      / \  
     5   2
        / \
       2   1


time: O(n*2^t/min(n))
space: O(t/min(n))
*/

public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subList = new ArrayList<>();

	this.dfs(nums, 0, target, 0, result, subList);

	return result;
}


/*
5,2,1  t=3
    ^
0 1 2

          /  |  \
         X   2
            / \   
           X   1
index=1
sum=2
sub=[2,1]
res=[[2,1]]
*/

private void dfs(int[] nums, int index, int target, int sum, List<List<Integer>> result, List<Integer> subList) {
	if(sum == target) {
		result.add(new ArrayList<>(subList));
	}

	for(int i = index; i < nums.length; i++) {
		if(sum + nums[i] > target) {
			continue;
		}
		subList.add(nums[i]);
		this.dfs(nums, i, target, sum + nums[i], result, subList);
		subList.remove(subList.size() - 1);
	}
	
}

}	