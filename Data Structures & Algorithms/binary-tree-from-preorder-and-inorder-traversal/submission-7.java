/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

// time complexity O(n), where n is the size of any of the input's array (they have the same size anyway).
//space complexity O(n), where n the number of the callstack size, corresponding, of the size of one of the input's array



class Solution {

int preorderIndex = 0;
Map<Integer, Integer> location = new HashMap<>();

//{2,0}{1,1}{3,1}{4,3}



public TreeNode buildTree(int[] preorder, int[] inorder) {
	for(int i = 0; i < inorder.length; i++) {
		location.put(inorder[i], i);
	}
//preorder = [1,2,3,4]
//inorder = [2,1,3,4]

//{2,0}{1,1}{3,1}{4,3}


	return this.dfs(preorder, 0, inorder.length - 1);

}

//1  2  3  4
//      ^
//2  1  3  4
//L  M     R
//      L  R
//0  1  2  3
//{2,0}{1,1}{3,1}{4,3}

// (1) 
//    -> (2)
//    ->


private TreeNode dfs(int[] preorder, int left, int right) {
	if (left > right) {
		return null;
	}

	int nodeValue = preorder[preorderIndex++];

	TreeNode node = new TreeNode(nodeValue);	
	int mid = location.get(nodeValue);

	node.left = dfs(preorder, left, mid - 1);
	node.right = dfs(preorder, mid + 1, right);

	return node;
}




}
