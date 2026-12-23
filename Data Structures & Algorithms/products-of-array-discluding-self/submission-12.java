class Solution {

public int[] productExceptSelf(int[] nums) {
	int [] result = new int[nums.length];

	result[0] = 1;

//1  2  4  6
//         ^
//0  1  2  3
//1  1  2  8
	for(int i= 1; i < nums.length; i++) {
		result[i] = result[i - 1] * nums[i - 1];
	}


//1  2  4  6 //postFix=48
//^
//0  1  2  3
//48  24  12  8
	int postFix = 1;
	for(int i = nums.length - 1; i >= 0; i--) {
		result[i] = result[i] * postFix;
		postFix = postFix * nums[i];
	}


	return result;

}
}  
