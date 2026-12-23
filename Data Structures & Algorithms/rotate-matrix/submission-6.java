class Solution {


/*
 I'm think of square matrix, and so recycling the input instead of init a new one.
I'm thinking of a way, to do it by swapping each edges values each time, so four by four and handle the matrix has an onion.

With a main loop and 4 pointers, left right top down, I defined the layers that we are going to manage and so the length and deepth of the edge that we are working one.
With a nested loop we are going to swapp each cell - 1 of the current edges/layer.

time: O(n*m) where n and m are height and width of the matrix but because it's square we can resume it to O(n^2).
space: O(1) we are recycling the input so we don't need extra memory.


*/


/*

   
   R     L

T  1  2  3

   4  5  6

B  7  8  9


   0  1  2

   L     R

T  7  4  1

   8  5  2

B  9  6  3



tmp=2
*/

public void rotate(int[][] matrix) {
    
	int left = 0;
	int right = matrix.length - 1;

	while(left < right) {
		int top = left;
		int bottom = right;
		
		for(int i = 0; i < right - left; i++) {
			int tmp = matrix[top][left + i];
			matrix[top][left + i] = matrix[bottom - i][left];
			matrix[bottom - i][left] = matrix[bottom][right - i];
			matrix[bottom][right - i] =  matrix[top + i][right];
			matrix[top + i][right] = tmp;
		}
		left++;
		right--;
	}


}
}
