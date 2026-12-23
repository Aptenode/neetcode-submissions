class Solution {

/*
I'm thinking of Rotate image And so manipulate the matrix as a onion.
First i'm gonna have a main loop handling the first layer. I have to save the position of the first cell of each layer.
With a nested loop i can move on each cell of each edge. And so each edge of each layer.
With the nested loop I have to run through length - 1.
I can use 4 additionnal list. At the end of the first layer I can merge all the edges in the result list.

         
         L        R

     T   1  2  3  4
     
         5  6  7  8
 
         9 10 11 12
   
     B  13 14 15 16  

         0  1  2  3

time: 0(n*m) we are going to run through it once.
space: O(n*m) we are going to store all the input once.


My idea can work only with square matrix.


         L     R

     T   1  2  3  4
     
         5  6  7  8
 
     B   9 10 11 12
     

         0  1  2  3


May be i can have 2 nested loop instead of one, first handling the cols, and second handling the rows.
The strategie is juste to handle the motion of the pointer to get each cells values.



*/
/*
         L  R

         1  2  3  4
     
       T 5  6  7  8
      
       B 9 10 11 12
      

         0  1  2  3


         L  R

         1  2  3
     
       T 4  5  6
       B
         0  1  2  3

[1,2,3,4,8]
*/
public List<Integer> spiralOrder(int[][] matrix) {
	List<Integer> result = new ArrayList<>();

	int left = 0;
	int top = 0;
	int right = matrix[0].length;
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
            for(int i = bottom - 1; i >= top; i--){
			    result.add(matrix[i][left]);
            }
            left++;
        }
	}    
    return result;
}
}













