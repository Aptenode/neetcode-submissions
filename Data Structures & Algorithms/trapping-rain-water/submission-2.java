

class Solution {
public int trap(int[] height) {
	if (height.length < 3) {
		return 0;
	}        



	int left = 0;
	int right = height.length - 1;
	int maxL = 0;
	int maxR = 0;
	int waterCounter = 0;

	while (left < right) {
		if (height[left] < height[right]) {
			if (height[left] >= maxL) {
				maxL = height[left];
			} else {
				waterCounter+= maxL - height[left];
			}
			left++;
		} else {
			if (height[right] >= maxR) {
				maxR = height[right];
			} else {
				waterCounter+= maxR - height[right];
			}
			right--;
		}
	}
	return waterCounter;
}
}
