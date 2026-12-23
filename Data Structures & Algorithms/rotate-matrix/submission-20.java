class Solution {

/*     
    time: O(N*M)
    space: O(1)

       L  R
    1  2  3  4 
 T  5  6  7  8
 B  9 10 11 12
   13 14 15 16


*/

public void rotate(int[][] matrix) {
	int left = 0;
	int right = matrix[0].length - 1;

	while(left < right) {
		int top = left;
		int bottom = right;

		for(int i = 0; i < right - left; i++) {
			int tmp = matrix[top][left + i];
			matrix[top][left + i] = matrix[bottom - i][left];
			matrix[bottom - i][left] = matrix[bottom][right - i];
			matrix[bottom][right - i] = matrix[top + i][right];
			matrix[top + i][right] = tmp;
		}

		left++;
		right--;
	}
}
}
