

class Solution {
    public int trap(int[] height) {
	if (height.length < 2) {
		return 0;
	}
	
	// 0,2,0,3,1,0,1,3,2,1
	
	int left = 0;
	int maxL = 0;
	int right = height.length - 1;
	int maxR = 0;
	int amountOfWater = 0;
	

	while (left < right) {
		if (height[right] < height[left]) {
			if (height[right] >= maxR) {
				maxR = height[right];
			} else {
				amountOfWater += maxR - height[right];
			}
			right--;
		} else {
			if (height[left] >= maxL) {
				maxL = height[left];
			} else {
				amountOfWater += maxL - height[left];
			}
			left++;
		}
	}
	return amountOfWater;
}
}
