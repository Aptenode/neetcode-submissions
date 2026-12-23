class Solution {


/*
time: O(n^t/min(n))
space: O(t/min(n))

[5,2,1] t= 3
     1



*/

public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subList = new ArrayList<>();

	this.dfs(nums, target, 0, 0, result, subList);
	
    	return result;
}

/*
[5,2,1] t= 3
     1
 0 1 2

index=2
sum=0
subList=[1,1,1]
result=[[2,1]]

*/

private void dfs(int[] nums, int target, int index, int sum, List<List<Integer>> result, List<Integer> subList) {
	if(sum == target) {
		result.add(new ArrayList(subList));
		return;
	}

	for(int i = index; i < nums.length; i++) {
		if(sum + nums[i] > target) {
			continue;
		}
		subList.add(nums[i]);
		this.dfs(nums, target, i, sum + nums[i], result, subList);
		subList.remove(subList.size() - 1);
	}
}


}
