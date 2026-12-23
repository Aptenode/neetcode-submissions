class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new  ArrayList<>();
        
        this.dfs(0, nums, target, 0, result, subset);

        return result;
    }


    private void dfs(int index, int[] nums, int target, int sum, List<List<Integer>> result, List<Integer> subset) {
        if (sum > target || index >= nums.length) {
            return;
        }

        if (sum == target) {
            result.add(new ArrayList<>(subset));
            return;
        }


        dfs(index + 1, nums, target, sum, result, subset);
        int currentNum = nums[index];
        subset.add(currentNum);
        dfs(index, nums, target, sum += currentNum, result, subset);

        subset.remove(subset.size() - 1);
    }
}
