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

class Solution {


/*
time: O(m+2^n) n is the length of preorder and m of inorder
space: O(m+n)

preorder = [1,2,3,4], 
            ^

inorder = [2,1,3,4]
           L M   R



*/

public TreeNode buildTree(int[] preorder, int[] inorder) {
    	Map<Integer, Integer> map = this.initInorderMap(inorder);
	
	return this.dfs(preorder, map, 0, inorder.length - 1);

}


/*
inorder=[2 , 1 ,3 ,4]
                   LR
         0   1  2  3

preorder = [1,2,3,4]  inordermap=[{2,0},{1,1}{3,2}{4,3}]
                  ^
            0 1 2 3

              1
            /   \
           2     3
         /  \  /   \
        N   N  N
*/
int preorderIndex = 0;

private TreeNode dfs(int[] preorder, Map<Integer, Integer> map, int left, int right) {
	if(left > right) {
		return null;
	}

	int nodeValue = preorder[preorderIndex++];
	TreeNode node = new TreeNode(nodeValue);

	node.left = this.dfs(preorder, map, left, map.get(nodeValue) - 1);
	node.right = this.dfs(preorder, map, map.get(nodeValue) + 1, right);

	return node;
}


/*
inorder = [2,1,3,4]
           ^
           0 1 2 3

[{2,0},{1,1}{3,2}{4,3}]
*/

private Map<Integer, Integer> initInorderMap(int[] inorder) {
	Map<Integer, Integer> map = new HashMap<>();

	for(int i = 0; i < inorder.length; i++) {
		map.put(inorder[i], i);
	}

	return map;
}


}
