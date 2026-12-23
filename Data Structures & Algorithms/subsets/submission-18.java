class Solution {

/*


I'm thinking off doing Something with a possibilities/decision tree. And using Backtracking to generate all the possibilities. from recursivity.

time: O(2^n), where n is the number of the input. So we are going to generate for each values all the possibilities, as an exponential manner.
space: O(n), O(h) h is the height of the tree and so recursively we are constructing our decision tree and so have the height of the tree in the call stack.



                          
                        /  \
                       []   [1]
                      / \    /  \
               []       [2] [1] [1,2]
            /\          /    \     /  \      /   \
           [] [3]     [2] [2,3] [1][1,3] [1,2] [1,2,3]

*/               

public List<List<Integer>> subsets(int[] nums) {
	List<List<Integer>> result = new ArrayList<>();
	List<Integer> subset = new ArrayList<>();

	this.dfs(nums, 0, result, subset);

    	return result;
}

/*
1 2
   ^
0 1

              []
             /  \
            [1]  []
           /\     /\
      [1,2]  [1] [2][]

[1,2]

[[1,2], ]

*/


private void dfs(int[] nums, int index, List<List<Integer>> result, List<Integer> subset) {
	//check the end condition
	if(index == nums.length) {
		result.add(new ArrayList<>(subset));
		return;
	}
	int value = nums[index++];
	subset.add(value);

	this.dfs(nums, index, result, subset);
	subset.remove(subset.size() - 1);

	this.dfs(nums, index, result, subset);	
}


}











