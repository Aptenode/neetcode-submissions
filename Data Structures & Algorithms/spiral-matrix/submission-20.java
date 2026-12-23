class Solution {

/*
I'm thinking of matrix manipulation, and so the analogie is to see the matrix as an onion. 
We are with a main loop run through each layer of the matrix. And with four nested loop we are going to run through each cell/value of each edges.
With pointers we are going to define the submatrix again and again.


time: O(n*m) where n est the width and m the height. We are going to run through it once.
space: O(n*m) we are going to save the matrix size in a list.


*/


/*

       L     R

       1  2  3  
     
     BT4  5  6

     




1  2  3 6 5 4



*/

public List<Integer> spiralOrder(int[][] matrix) {
	List<Integer> result = new ArrayList<>();

	int left = 0;
	int right = matrix[0].length;
	int top = 0;
	int bottom = matrix.length;
	
	while(left < right && top < bottom) {
		
		for(int i = left; i < right; i++) {
			result.add(matrix[top][i]);
		}
		top++;

		for(int i = top; i < bottom; i++) {
			result.add(matrix[i][right - 1]);
		}
		right--;
		
		if(top < bottom) {
			for(int i = right - 1; i >= left; i--) {
				result.add(matrix[bottom - 1][i]);
			}
			bottom--;	
		}
		

		if(left < right) {
			for(int i = bottom  - 1; i >= top; i--) {
				result.add(matrix[i][left]);
			}
			left++;
		}
	}

	return result;

}
}



















