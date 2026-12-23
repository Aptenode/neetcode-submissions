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
    time: O(N)
    space: O(N)

BFS traversal

[1,2,3,4,5,6,7]

               1
            /     \
           2       3
        /    \    /    \
       4      5  6      7


deque=[5,6,7]

level=[4]
res=[[1],[2,3],[4,5,6,7]]
*/

public List<List<Integer>> levelOrder(TreeNode root) {
	List<List<Integer>> result = new ArrayList<>();

	if(root == null) {
		return result;
	}

	Deque<TreeNode> deque = new ArrayDeque<>();
	deque.addLast(root);

	while(!deque.isEmpty()) {
		int snapshot = deque.size();
		List<Integer> nodesLevel = new ArrayList<>();

		for(int i = 0; i < snapshot; i++) {
			TreeNode current = deque.removeFirst();
			nodesLevel.add(current.val);
			
			TreeNode left = current.left;
			TreeNode right = current.right;
			
			if(left != null) {
				deque.addLast(left);
			}
			if(right != null) {
				deque.addLast(right);
			}
		}
		result.add(new ArrayList<>(nodesLevel));
	}

	return result;
}
}
