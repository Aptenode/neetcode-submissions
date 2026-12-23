class Solution {
/*     
    time: O(N)
    space: O(N)

    nums = [1, 2, 3, 3]
                     ^
    set=[1,2,3]
*/
    public boolean hasDuplicate(int[] nums) {
        if(nums.length == 0) {
            return false;
        }

        Set<Integer> uniques = new HashSet<>();

        for(int num : nums) {
            if(!uniques.add(num)) {
                return true;
            }
        }

        return false;
    }
}