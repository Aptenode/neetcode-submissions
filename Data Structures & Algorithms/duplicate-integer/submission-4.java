class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums == null) {
            return false;
        }

        Set<Integer> checker = new HashSet<>();

        for(int num : nums) {
            if (!checker.add(num)) {
                return true;
            }
        }
        return false;
    }
}