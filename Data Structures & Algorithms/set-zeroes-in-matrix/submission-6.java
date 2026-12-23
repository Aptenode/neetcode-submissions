class Solution {

/*


Because of the constrains of the challenge, i supposed I have to recycling the input matrix.

I'm thinking of running through each cell of the matrix with an main loop, if I cross an zero with an nested loop with four pointers, i have to spread 0 and so move left-- rigth++ top-- bottom++ and do it again and again until left >=0 || top >=0..
I just need to move the pointers only if next val there are not going to be out of scope.

time: O(n*m*max(n,m)) i'm gonna run through all the matrix so O(n*m) and each time with the nested loop i'm gonna run through the top and bottom and right and left so max(n, m). where n is the width and m is the height.
space: O(1) we recycling the input so it's fix.


After speaking with you.


I need to scan first all the matrix and find a way to save the coordinates or the cell that is the first zero to avoid corrupt my matrix. But without any additionnal space it make it harder.
Based on the constraints the max value of a cell is < Integer.MAX_VALUE. So i could replace the first 0 with Integer.MAX_VALUE by running through all the matrix. Run again through it and do the strategy to spread with four pointer, from the start point all the cell in four direction with 0. At the end replace all the Integer.MAX_VALUE by 0
So O(n*m) + O(n*m) + O(n*m) = O(n*m)

Last talk


I'm going to run through the matrix, and each time I'm going to check if the current cell is a zero, if it is i'm gonna update the current[0][j] to 0 and current current[i][0] to zero.At the end i Just need to run again through tha matrix once, and each time i find the begining of a col or row set to 0 i'm gonna run through the whole row or col to update it to 0.



*/

private final static int ZERO = 0;

/*

firstRowCell=true

             0  0
             1  1


*/

public void setZeroes(int[][] matrix) {

	boolean firstRowCell = false;

	for(int row = 0; row < matrix.length; row++) {
		for(int col = 0; col < matrix[row].length; col++) {
			int cell = matrix[row][col];
			if(cell == ZERO) {
				if(row == ZERO) {
					firstRowCell = true;
				} else {
					matrix[row][0] = ZERO;
				}
				matrix[0][col] = ZERO;
			}
		}
	}    

	

	for(int row = 1; row < matrix.length; row++) {
		if(matrix[row][0] == ZERO) {
			this.fillRowWithZero(row, matrix);
		}
	}
	for(int col = 0; col < matrix[0].length; col++) {
		if(matrix[0][col] == ZERO) {
			this.fillColWithZero(col, matrix);
		}
	}

    if(firstRowCell == true) {
		this.fillRowWithZero(0, matrix);
	}


}

private void fillColWithZero(int col, int[][] matrix) {
	for(int row = 0; row < matrix.length; row++) {
		matrix[row][col] = ZERO;
	}

}


private void fillRowWithZero(int row, int[][] matrix) {
	for(int col = 0; col < matrix[0].length; col++) {
		matrix[row][col] = ZERO;
	}
}

}










