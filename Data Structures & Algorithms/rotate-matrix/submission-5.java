class Solution {


/*
I'm thinking of using pointers and the fact that i need to handle the matrice as a onion and so by layer.

I'm gonna have a main loop, handling the layers with 4 pointers, left right, top bottom. I'm running through it while (left < right).
With a nested loop i'm gonna move on each cells edges of the matrice. and each lap swapping the four values, by starting counter-clockise to have to store only the first cell in a temp variable.


time: O(n*m) we are going to run through each value of the matrice, once.

space: O(1) we are only using primitive variable.


*/


/*

   L           R

T  1   2   3   4
 
   5   6   7   8

B  9  10  11  12
 

   0   1   2   3

i=1

tmp=  2

   L           R

T  9   5   .   1
 
   .   .   .   .

B 12   .   .   4

   1   2

   3   4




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
			matrix[bottom - i][left] = matrix[right][bottom - i];
			matrix[right][bottom - i] = matrix[top + i][right];
            matrix[top + i][right] = tmp;
		}

		left++;
		right--;
	}


}
}
