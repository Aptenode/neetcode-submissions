class Solution {


/*

     L       R
   T 1  2  3
     4  5  6
   B

time: O(n*m)
space: O(1) auxiliary space; O(n*m) with the result list.




     L     R
     1  2  3
   T 1  2  4
   B 4  5  6
   


[1,2,3,4,6,5,4]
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
