class Solution {

/*

I'm thinking of matrix manipulation.
And recycling the input so no need of additionnal space.

I'm using the technique of recycling the first row and col to set if there is a need to fill the full row or col with zero. The only one trick is to not use the first cell of the matrix for the row, i'm gonna use an tmp variable.

First i'm going to run through the matrix once. Each time i'm crossing the path of a '0', i'm gonna set the first cell of the row and col to 0 except for the first row  i'm gonna update the tmp variable

tmp=fase

   1  2  2  1
 
   3  2  6  1
   
   1  8  2  5


time: O(n*m)
space: O(1)

*/

private final static int ZERO = 0;
/*

fillFirstRow=false

   0  0  0  1
 
   0  0  0  0
 
   0  0  0  0

*/



public void setZeroes(int[][] matrix) {
	
	boolean fillFirstRow = false;

    	for(int row = 0; row < matrix.length; row++) {
		for(int col = 0; col < matrix[0].length; col++) {
			int cell = matrix[row][col];
			if(cell == ZERO) {
				if(row == 0) {
					fillFirstRow = true;
				} else {
                    matrix[row][0] = ZERO;
				}
				
				matrix[0][col] = ZERO;
			}
		}
	}

	for(int row = 1; row < matrix.length; row++) {
		for(int col = 1; col < matrix[0].length; col++) {
			if(matrix[row][0] == ZERO || matrix[0][col] == ZERO) {
				matrix[row][col] = ZERO;
			}			
		}
	}

    if(matrix[0][0] == ZERO) {
		for(int row = 0; row < matrix.length; row++) {
			matrix[row][0] = ZERO;
		}

	}

	if(fillFirstRow == true) {
		for(int col = 0; col < matrix[0].length; col++) {
			matrix[0][col] = ZERO;		
		}

	}
}
}
