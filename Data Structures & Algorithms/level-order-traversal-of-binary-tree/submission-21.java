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

//time: O(n) where n is the number of nodes in the tree.
//space: O(n), using a bfs i'm storing each level of node in a deque and so n corresponding at the breadphest level of the tree.


//[1,2,3,4,5,6,7]
/*
		1
              /   \
             2     3
            / \   / \
           4   5  6  7

deque=[]
currentNodes=[4,5,6,7]
result[[1], [2,3], [4,5,6,7]]
*/


public List<List<Integer>> levelOrder(TreeNode root) {
	if(root == null) {
		return new ArrayList<>();
	} 
	List<List<Integer>> result = new ArrayList<>();
	Deque<TreeNode> deque = new ArrayDeque<>();
	deque.addLast(root);

	while(!deque.isEmpty()) {
		int nbNodes = deque.size();
		List<Integer> currentNodes = new ArrayList<>();
		for(int i = 0; i < nbNodes; i++) {
			TreeNode current = deque.removeFirst();
			currentNodes.add(current.val);

			if(current.left != null) {
				deque.addLast(current.left);
			}
			if(current.right != null) {
				deque.addLast(current.right);
			}

		}

		result.add(currentNodes);

	}

	
   return result;
}
}

