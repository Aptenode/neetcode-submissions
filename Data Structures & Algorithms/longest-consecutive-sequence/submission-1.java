class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("The input can't be null");
        }

        Set<Integer> numsWithoutDuplication = new HashSet();

        for (int value : nums) {
            numsWithoutDuplication.add(value);
        }

        int maxStreak = 0;
        for (Integer element: numsWithoutDuplication) {

            if (!numsWithoutDuplication.contains(element - 1)) {
                
                int currentElement = element;
                int currentStreak = 1;

                while (numsWithoutDuplication.contains(currentElement + 1)) {
                    currentElement++;
                    currentStreak++;
                }
                maxStreak = Math.max(currentStreak, maxStreak);
            }
        }
        return maxStreak;
    }
}
