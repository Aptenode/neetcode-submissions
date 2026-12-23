class Solution {


/*

tmp=2
        L R
  T   1 2 3 4
      5 6 7 8
  B   9 101112
      13141516


        LR
  T   7 4 1
      8 5 2
  B   9 6 3


time:O(n*m)
space:O(1)

*/

public void rotate(int[][] matrix) {
	
	int left= 0;
	int right = matrix[0].length - 1;
	
	while(left < right) {

		int top = left;
		int bottom = right;

		for(int i = 0; i < right - left; i++) {
			int tmp = matrix[top][left + i];
			
			matrix[top][left + i] =  matrix[bottom - i][left]; 
			matrix[bottom - i][left] = matrix[bottom][right - i];
			matrix[bottom][right - i] = matrix[top + i][right];
			matrix[top + i][right] = tmp;
		}

		left++;
		right--;
	}

}
}
