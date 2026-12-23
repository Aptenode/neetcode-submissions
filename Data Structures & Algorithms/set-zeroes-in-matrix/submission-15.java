class Solution {

/*

time: O(n*m)   
space: O(1)

        1 3 5 0
        2 1 2 0
        2 1 2 0


*/

private final static int TARGET = 0;

public void setZeroes(int[][] matrix) {
	boolean fillFirstRow = false;    

	for(int row = 0; row < matrix.length; row++) {
		for(int col = 0; col < matrix[0].length; col++) {
			int cell = matrix[row][col];
		
			if(cell == TARGET) {
				if(row == 0) {
					fillFirstRow = true;
				} else {
					matrix[row][0] = TARGET;
				}
				matrix[0][col] = TARGET;
			}
			
		}
	}

	for(int row = 1; row < matrix.length; row++) {
		for(int col = 1; col < matrix[0].length; col++) {
			if(matrix[0][col] == TARGET || matrix[row][0] == TARGET ) {
				matrix[row][col] = TARGET;
			}
		}
	}

	if(matrix[0][0] == TARGET) {
		for(int row = 0; row < matrix.length; row++) {
			matrix[row][0] = TARGET;
		}
	}

	if(fillFirstRow == true) {
		for(int col = 0; col < matrix[0].length; col++) {
			matrix[0][col] = TARGET;
		}
	}

}
}
