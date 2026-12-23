class Solution {

/*
I'm thinking of using pointer and recursivity. So i'm going to use a map to get the index of the preorder value in the inorder.
And so with a pointer on preorder we can construct the left and right child recursively by Moving through the inorder array and three pointers.

time: O(n + m) where n is the number of element of the preorder array and m the number of element of the inorder array. We are going to run through them once to create the tree.
space: O(n), O(h) the height of the tree, in case of an unbalance tree, look like a linked list, we are going to have the height of the tree as call in the call stack corresponding of the length of one of two array + we are going to store all the inorder element in a map so O(n) so O(n) + O(n) => O(n)

preorder = [1  2  3  4] 
                     ^
inorder =  [2  1  3  4]
                 LM  R 
            0  1  2  3

coordinates[{2,0}{1,1}{3,2}{4,3}]


                    1
                /      \
              2         3
             /\         /\
            N  N       N  4  
*/

public TreeNode buildTree(int[] preorder, int[] inorder) {
	int[] index = new int[1];
	Map<Integer, Integer> coordinates = this.getInorderCoordinates(inorder);
	
	return this.dfs(preorder, index, coordinates, 0, inorder.length - 1);
}

private TreeNode dfs(int[] preorder, int[] index, Map<Integer, Integer> coordinates, int left, int right) {
	if(left > right) {
		return null;
	}
	int currentIndex = index[0]++;
	int currentVal = preorder[currentIndex];
	TreeNode node = new TreeNode(currentVal);

	int mid = coordinates.get(currentVal);

	node.left = this.dfs(preorder, index, coordinates, left, mid - 1); 
	node.right = this.dfs(preorder, index, coordinates, mid + 1, right); 

	return node;
}



private Map<Integer, Integer> getInorderCoordinates(int[] inorder) {
	Map<Integer, Integer> coordinates = new HashMap<>();

	for(int i = 0; i < inorder.length; i++) {
		int value = inorder[i];
		coordinates.put(value, i);
	}


	return coordinates;
}

}