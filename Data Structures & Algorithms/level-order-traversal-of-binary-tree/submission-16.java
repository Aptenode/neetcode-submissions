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
public List<List<Integer>> levelOrder(TreeNode root) {
	if(root == null) {
		return new ArrayList();
	}
	
	//[1,2,3,4,5,6,7]


	List<List<Integer>> result = new ArrayList();
	Deque<TreeNode> queue = new ArrayDeque<>();
	
	queue.addLast(root);

// (1)
//   -> (2)
//         -> (4)
//         -> (5)
//   -> (3)
//         -> (6)
//         -> (7)
//(
//4
//[4,5,6,7]
//[[1],[2,3],[4,5,6,7]]

	while(!queue.isEmpty()) {
		List<Integer> levelValues = new ArrayList();
		int currentSize = queue.size();

		for(int i = 0; i < currentSize; i++) {
			TreeNode currentNode = queue.removeFirst();
			levelValues.add(currentNode.val);
			
			if (currentNode.left != null) {
				queue.addLast(currentNode.left);
			}
			if (currentNode.right != null) {
				queue.addLast(currentNode.right);
			}
		}

		result.add(levelValues);

	}

	return result;
}
}
