class Solution {

/*     
    time: O(N)
    space: O(1)

    1,7,2,5,4,7,3,6
      L         R
    0 1 2 3 4 5 6 7

    max=36
    min=
    width=
*/

public int maxArea(int[] heights) {
    int maxArea = 0;
    int left = 0;
    int right = heights.length - 1;
    while(left < right) {
        int minHeight = Math.min(heights[left], heights[right]);
        int width = right - left;
        maxArea = Math.max(maxArea, minHeight * width);

        if(minHeight == heights[left]) {
            left++;
        } else {
            right--;
        }
    }

    return maxArea;
}
}
