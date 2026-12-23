class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        if (k > nums.length) {
            throw new IllegalArgumentException("The input is not correct");
        }

        Deque<Integer> queue = new ArrayDeque<>();
        int[] result = new int[nums.length - k + 1];
        int left = 0;

        //1 2 1 0 4 2 6   //k = 3
        //  L     R 
        //2 

        for (int right = 0; right < nums.length; right++) {
                int rValue = nums[right];
                while(!queue.isEmpty() && nums[right] > nums[queue.getLast()]) {
                    queue.removeLast();
                }
                queue.addLast(right);

                if (left > queue.getFirst()) {
                    queue.removeFirst();
                }

                if (right + 1 >= k) {
                    result[left] = nums[queue.getFirst()];
                    left++;
                }
        }
        return result;
    }
}

