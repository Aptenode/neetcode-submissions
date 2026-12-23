class Solution {

/*

I'm thinking of squarred matrix manipulation. I'm gonna recycling the input by swapping 4 cells by for cells.
I'm gonna with pointers and a first loop to handle the first edges from outter to inner as an oinion.
With a nested loop i'm gonna manage each edges values - 1 to swappe.


time: O(n*m) where n is the width and m the height we can reduce it to n^2 because it's a square.
space: O(1) we are going to recycling the input and so not use any additionnal space.


*/


/*

         L           R

  T      1   2   3   4
       
         5   6   7   8
 
         9  10  11  12

  B     13  14  15  16


         L           R

  T      .   .   .   .
       
         .   .   .   .
 
         .   .   .   .

  B      .   .   .   .
 
         0   1   2   3


*/

public void rotate(int[][] matrix) {
    

	int left = 0;
	int right =  matrix.length - 1;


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



