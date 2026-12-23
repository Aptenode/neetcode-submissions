class Solution {
public int[] productExceptSelf(int[] nums) {

	
	int[] result = new int[nums.length];
	result[0] = 1;	

	//1  2  4  6
	//1  1  2  8
	//         I
	for(int i = 1; i < nums.length; i++) {
		result[i] = result[i - 1] * nums[i - 1];
	}

	
	int postFix = 1;
	//1  2  4  6 //postFix=48
	//48  24  12  8
	//I
	for(int i = nums.length - 1; i >= 0; i--) {
		result[i] = result[i] * postFix;
		postFix = nums[i] * postFix;
	}

	return result;
}
}  
