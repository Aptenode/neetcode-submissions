class Solution {
public List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> subset = new ArrayList<>();

    this.dfs(0, nums, result, subset);
    
    return result;
}

private void dfs(int index, int[] nums, List<List<Integer>> result, List<Integer> subset) {
    if (index >= nums.length) {
        result.add(new ArrayList<>(subset));
        return;
    }

    this.dfs(index + 1, nums, result, subset);
    subset.add(nums[index]);
    this.dfs(index + 1, nums, result, subset);


    subset.remove(subset.size() - 1);    
}

}
