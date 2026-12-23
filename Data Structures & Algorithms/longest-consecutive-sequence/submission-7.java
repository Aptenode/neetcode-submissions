class Solution {

    public int longestConsecutive(int[] nums) {
        if (nums == null  || nums.length == 0) {
            return 0;
        }

// 2,20,4,10,3,4,5
        Set<Integer> suits = new HashSet<>();

        for(int number :nums) {
            suits.add(number);
        }
 
 // 2,20,10,3,4,5

        int counter = 1;
        int maxCounter = 1;

        for (Integer number :suits) {
            if (suits.contains(number - 1)) {
                continue;
            }

            while(suits.contains(number + counter)) {
                counter++;
            }

            if (maxCounter < counter) {
                maxCounter = counter;
            }
            counter = 1;
        }
        return maxCounter;
    }
}
