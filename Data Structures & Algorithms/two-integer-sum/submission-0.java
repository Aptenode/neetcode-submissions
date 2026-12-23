class Solution {
    public int[] twoSum(int[] nums, int target) {
        if (nums.length < 2 || nums == null) {
            throw new IllegalArgumentException("The arguments are Illegals");
        }
        HashMap<Integer, Integer> store = new HashMap<>();
        
        for(int i=0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (store.containsKey(diff)) {
                return new int[] {store.get(diff), i};
            }
            store.put(nums[i], i);
        }

        return new int[]{};
    }
}
