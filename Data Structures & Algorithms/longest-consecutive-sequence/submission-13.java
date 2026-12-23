class Solution {
    int longestConsecutive(int[] nums) {
            if (nums.length < 1) {
                return 0;
            }

        Set<Integer> checker = new HashSet<>();

        for(int num: nums) {
            checker.add(num);
        }

        int maxSequence = 0;
        int counter = 1; 

        for(Integer num : checker) {
            if (checker.contains(num - 1)) {
                continue;
            }

            while(checker.contains(num + counter)) {
                counter++;
            }
            maxSequence = Math.max(maxSequence, counter);
            counter = 0;
        }
        return maxSequence;
    }
}