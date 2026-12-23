class Solution {
    public int maxArea(int[] heights) {
        if (heights == null) {
            throw new IllegalArgumentException("The input can't be null");
        }


        int left = 0;
        int right = heights.length - 1;
        int maxArea = 0;

        while (left < right) {
            int leftValue = heights[left];
            int rightValue = heights[right]; 
            int distance = right - left;
            int smallestSide = Math.min(leftValue, rightValue);
            int area = distance * smallestSide;

            if (area > maxArea) {
                maxArea = area;
            }
            int minValue = Math.min(leftValue, rightValue);
            if (minValue == leftValue) {
                left++;
            }
            if (minValue == rightValue) {
                right--;
            }
        }

        return maxArea;
    }
}
