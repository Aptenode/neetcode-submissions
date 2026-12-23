class Solution {
public int trap(int[] height) {


	int left = 0;
	int right = height.length - 1;
	int record = 0;	
	int maxLeft = 0;
	int maxRight = 0;


        //0  2  0  3  1  0  1  3  2  1
	//                  L  R
	//0  1  2  3  4  5  6  7  8  9
	//maxLeft=3    // maxRight=3 // record=9


	while(left < right) {
		if(height[left] <= height[right]) {
			if (height[left] < maxLeft) {
				record = record + (maxLeft - height[left]);
			} else {
				maxLeft = height[left];
			}
			left++;
		} else {
			if(height[right] < maxRight) {
				record = record +  (maxRight - height[right]);
			} else {
				maxRight = height[right];
			}
			right--;
		}
	}

	return record;
}
}
