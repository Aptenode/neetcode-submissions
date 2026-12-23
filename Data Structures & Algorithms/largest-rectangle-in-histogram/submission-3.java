class Solution {
    public int largestRectangleArea(int[] heights) {
        if (heights.length < 2) {
            return heights[0];
        }

        Stack<int[]> stack = new Stack();
        int maxArea = 0;
        // 7 1 7 2 2 4
        //         I
        // [1, 0]

        // 7
        for (int i = 0; i < heights.length; i++) {
            int currentHeight = heights[i];
            int widthBegining = i;
            while (!stack.isEmpty() && stack.peek()[0] > currentHeight) {
                int[] previousElement = stack.pop();
                int previousHeight = previousElement[0];
                int previousIndex = previousElement[1];
                widthBegining = previousIndex;
                int previousWidth = i - previousIndex;
                int previousArea =  previousHeight * previousWidth;
                maxArea = Math.max(maxArea, previousArea);
            }
            stack.push(new int[] {currentHeight, widthBegining});
        }

        while (!stack.isEmpty()) {
            int[] currentElement = stack.pop();
            int currentHeight = currentElement[0];
            int currentIndex = currentElement[1];
            int currentArea = currentHeight * (heights.length - currentIndex);
            maxArea = Math.max(maxArea, currentArea);

        }
        return maxArea;
    }
}
