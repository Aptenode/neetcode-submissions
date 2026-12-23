class Solution {

/*

f   1  2  5  0

    1  2  0  0
  
    1  2  5  6

time: O(n*m)
space: O(1)

*/

private final int TARGET = 0;

public void setZeroes(int[][] matrix) {
	boolean firstRowFillWithZero = false;

	for(int row = 0; row < matrix.length; row++) {
		for(int col = 0; col < matrix[row].length; col++) {
			int cell = matrix[row][col];
			if(cell == TARGET) {
				if(row == 0) {
					firstRowFillWithZero = true;
				} else {
					matrix[row][0] = TARGET;
				}
				matrix[0][col] = TARGET;
			}
	
		}
	}

	for(int row = 1; row < matrix.length; row++) {
		for(int col = 1; col < matrix[row].length; col++) {
			if(matrix[row][0] == TARGET || matrix[0][col] == TARGET) {
				matrix[row][col] = TARGET;
			}
		}
	}


	if(matrix[0][0] == TARGET) {
		for(int row = 0; row < matrix.length; row++) {
			matrix[row][0] = TARGET;
		}
	}

	if(firstRowFillWithZero == true) {
		for(int col = 0; col < matrix[0].length; col++) {
			matrix[0][col] = TARGET;
		}
	}

}
}
