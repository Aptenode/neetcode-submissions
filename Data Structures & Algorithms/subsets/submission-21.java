class Solution {
/*     
    time: O(N*2^N)
    space: O(N)


    1,2,3
          ^

[1,2,3]

            /      \
           []       1
          /  \    /   \
        []    2  1    1,2
        /\   / \
      []  3 2  2,3
*/
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();

        dfs(nums, 0, subset, result);

        return result;
    }

    /*
    
    1,2,3
    ^

[]
[[1,2,3],[1,2],[1,3][1][2,3][2]]

            /      \
           []       1
          /  \    /   \
        []    2  1    1,2
        /\   / \
      []  3 2  2,3
    
    */

    private void dfs(int[] nums, int index, List<Integer> subset, List<List<Integer>> result) {
        if(index == nums.length) {
            result.add(new ArrayList<>(subset));
            return;
        }

        subset.add(nums[index]);

        dfs(nums, index + 1, subset, result);
        subset.remove(subset.size() - 1);

        dfs(nums, index + 1, subset, result);
    }
}
