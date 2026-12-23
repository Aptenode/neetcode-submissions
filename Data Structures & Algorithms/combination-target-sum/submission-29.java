class Solution {

/*

5,2,1  t=4
    ^

2 1 1

1 1 1 1


time: O(n^t/min(n))
space: O(t/min(n))

*/

public List<List<Integer>> combinationSum(int[] nums, int target) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subList = new ArrayList<>();

	this.dfs(nums, 0, target, 0, subList, result);

	return result;
}

/*


5,2,1  t=2
    ^
0 1 2
sum=0
sub=[1,1]
res=[[2]]
*/

private void dfs(int[] nums, int index, int target, int sum, List<Integer> subList, List<List<Integer>> result) {
	if(sum == target) {
		result.add(new ArrayList<>(subList));
		return;
	}

	for(int i = index; i < nums.length; i++) {
		if(sum + nums[i] > target) {
			continue;
		}
		
		subList.add(nums[i]);

		this.dfs(nums, i, target, sum + nums[i], subList, result);

		subList.remove(subList.size() - 1);
	}

}



}












