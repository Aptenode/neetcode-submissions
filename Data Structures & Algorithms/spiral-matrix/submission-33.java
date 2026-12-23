class Solution {

/*

time: O(n*m)
space: O(1) for auxiliary space and O(n) for total space with return list


    0  1  2  3
    L        R

0   1, 2, 3, 4

1 T 5, 6, 7 ,8

2 B 9,10,11,12

3 


[1, 2, 3, 4, 8, 12, 11, 10, 9]
*/

public List<Integer> spiralOrder(int[][] matrix) {	
	List<Integer> result = new ArrayList<>();

	int left = 0;
	int top = 0;
	int bottom = matrix.length;
	int right = matrix[0].length;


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
