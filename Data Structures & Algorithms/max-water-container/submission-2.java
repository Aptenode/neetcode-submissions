
// Pattern: TwoPointers 
// Time complexity: O(n), a run through n each value one time, so it's linear.
// Space complexity: O(1), only fix basic variable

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
            if (smallestSide == leftValue) {
                left++;
            }
            if (smallestSide == rightValue) {
                right--;
            }
        }

        return maxArea;
    }
}
