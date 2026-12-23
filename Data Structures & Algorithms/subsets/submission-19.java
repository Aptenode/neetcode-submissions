class Solution {

/*


time: O(2^n)
space: O(n)
*/



public List<List<Integer>> subsets(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subList = new ArrayList<>();

	this.dfs(nums, 0, result, subList);
	
	return result;
}

/*


 
                     /            \
                    []            [1]
                  /   \           /       \    
                []     [2]       [1]     [1,2]
              / \      / \       / \      /    \
             []  [3] [2] [2,3] [1][1,3]  [1,2]  [1,2,3]

 1,2,3
       ^
 0 1 2

res=[[1,2,3],[1,2]]
sub=[1]
 
*/

private void dfs(int[] nums, int index, List<List<Integer>> result, List<Integer> subList) {
	if(index == nums.length) {
		result.add(new ArrayList<>(subList));
		return;
	}

	int current = nums[index];
	subList.add(current);
	
	this.dfs(nums, index + 1, result, subList);

	subList.remove(subList.size() - 1);

	this.dfs(nums, index + 1, result, subList);
}
}
