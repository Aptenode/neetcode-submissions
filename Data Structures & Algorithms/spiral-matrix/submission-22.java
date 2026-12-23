class Solution {

/*
I'm thinking of handling the matrix as an onion with layers.
So the idea is to use 4 pointers, to define the limit of the matrix and so the layer. Each time we are going to read each val of each edge.
We are going to start with the first edge and run all the values, move the top pointer to read the right eage after that move the right limit to right - 1 ..

time: O(n*m) we are going to run through the matrix once.
space: O(1) the auxiliary space is O(1) we need only primitive pointers, in addition we return a list of the size of the matrix so the global space is O(n).

*/


/*
             L  R
       
          1  2  3

      T   4  5  6
          
      B   7  8  9
     
4
1  2  3  6 9 8  7 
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
			for(int i = bottom - 1; i >= top; i--) {
				result.add(matrix[i][left]);
			}
			left++;
		}
	}

    return result;
}
}


