class Solution {

/*

I'm thinking of using first preorder array to defined the current node and inorder to get the direction. I'm gonna create the tree recursively by using a dfs, and pointer Moving on inorder array. By using a map of corrdinate i'm going to be able to get the position of current node in the inorder array, and be able to move my pointer.


            [1,2,3,4], inorder = [2,1,3,4]
                 ^                    LM R

                       1
                    /     \
                    2      3
                            \
                             4

time: O(n + m), where n	is the length of preorder array, and m the length of inorder, array we are going to run to each other once. because they have the same value we can reduce it to O(n)
space: O(n) whe are going to have the size of the map equal to inorder length, in addition we are going to have the heigh of the tree as call in the call stack.
*/

public TreeNode buildTree(int[] preorder, int[] inorder) {
	Map<Integer, Integer> coordinates = this.initInorderCoordinates(inorder);

	return this.dfs(preorder, new int[] {0}, 0, inorder.length - 1, coordinates);

}
/*
preorder = [1  2  3  4] 
                      ^
inorder =  [2  1  3  4]
                     LMR                    
            0  1  2  3

                       1
                    /     \
                   2       3 
                            \
                             
currentVal=1
*/


private TreeNode dfs(int[] preorder, int[] index, int left, int right, Map<Integer, Integer> coordinates) {
	if(left > right) {
		return null;
	}
    int currentIndex = index[0]++;
	int currentVal = preorder[currentIndex];
	TreeNode node = new TreeNode(currentVal);

	int mid = coordinates.get(currentVal);
	
	node.left = this.dfs(preorder, index, left, mid - 1, coordinates);
	node.right = this.dfs(preorder, index, mid + 1, right, coordinates);
	
	return node;
}


private Map<Integer, Integer> initInorderCoordinates(int[] inorder) {
	Map<Integer, Integer> coordinates = new HashMap<>();

	for(int i = 0; i < inorder.length; i++) {
		coordinates.put(inorder[i], i);
	}

	return coordinates;
}

}







