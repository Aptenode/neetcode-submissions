class Solution {
    public boolean hasDuplicate(int[] nums) {
        if (nums.length < 2) {
            return false;
        }

        Set<Integer> store = new HashSet<>();

        for (int value : nums) {
            if (!store.add(value)) {
                return true;
            }
        }
        return false;
    }

    // public boolean hasDuplicate(int[] nums) {
    //     if (nums.length < 2) {
    //         return false;
    //     }

    //     Map<Integer, Integer> store = new HashMap<>();

    //     for (int i = 0; i < nums.length; i++) {
    //         int value = nums[i];
    //         if (store.containsKey(value)) {
    //             return true;
    //         }
    //         store.put(value, i);
    //     }

    //     return false;
    // }
}