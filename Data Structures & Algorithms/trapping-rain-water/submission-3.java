class Solution {
public int trap(int[] height) {

	int maxArea = 0;



	int left = 0;
	int right = height.length -1;
	int maxLeft = 0;
	int maxRight = 0;


	//0  2  0  3  1  0  1  3  2  1
	//         L        R 
	//0  1  2  3  4  5  6  7  8  9
	//maxLeft=2 //maxRight= 3
	//maxArea=2
	while(left < right) {
		if (height[left] < height[right]) {
			if (height[left] <= maxLeft) {
				int currentArea = (maxLeft - height[left]);
				maxArea = maxArea + currentArea;
			} else {
				maxLeft = height[left];				
			}
			left++;
		} else {
			if (height[right] <= maxRight) {
				int currentArea =  maxRight - height[right];
				maxArea = maxArea + currentArea;
			} else {
				maxRight = height[right];
			}
			right--;
		}
	}
	return maxArea;
}
}
