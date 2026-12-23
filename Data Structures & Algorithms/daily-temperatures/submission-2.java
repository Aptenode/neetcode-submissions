class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        if (temperatures.length < 2) {
            return new int[] { 0 };
        }
        Stack<Integer> stack = new Stack<>();
        int[] result = new int[temperatures.length];

        // 30 38 30 36 35 40 28
        //  0  1  2  3  4  5  6
        //                    i
        // stack =  5 6
                // 40 28
        // res = 1 4 1 2 1 0 0

        for(int i = 0; i < temperatures.length; i++) {
            int currentTemp = temperatures[i];
            while(!stack.isEmpty() && temperatures[stack.peek()] < currentTemp) {
                result[stack.peek()] = i - stack.peek();
                stack.pop();
            }
            stack.push(i);
        }
        return result;
    }
}
