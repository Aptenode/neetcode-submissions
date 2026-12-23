class Solution {

/*

time: O(n*m)
space: O(1)

flag=t

  [1,0,0],
  [1,0,0],
  [0,0,0]

*/

private final int TARGET = 0;

public void setZeroes(int[][] matrix) {

	boolean firstRowToFillWithZero = false;
    
	for(int row = 0; row < matrix.length; row++) {
		for(int col = 0; col < matrix[0].length; col++) {
			if(matrix[row][col] == TARGET) {
				if(row == 0) {
				 	firstRowToFillWithZero = true;
				} else {
					matrix[row][0] = TARGET;
				}

				matrix[0][col] = TARGET;
			}

			
		}
	}


	for(int row = 1; row < matrix.length; row++) {
		for(int col = 1; col < matrix[0].length; col++) {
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

	if(firstRowToFillWithZero) {
		for(int col = 0; col < matrix[0].length; col++) {
			matrix[0][col] = TARGET;
		}
	}
}
}
