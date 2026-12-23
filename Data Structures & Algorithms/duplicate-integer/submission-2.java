class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length < 2) {
            return false;
        }

        Set<Integer> store = new HashSet<>();

        for (int value: nums) {
            if (!store.add(value)) {
                return true;
            }
        }
        return false;
    }
}