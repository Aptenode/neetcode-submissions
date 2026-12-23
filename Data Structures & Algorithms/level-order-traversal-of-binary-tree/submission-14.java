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
    if (root == null) {
        return new ArrayList();
    }

    Deque<TreeNode> queue = new ArrayDeque<>();
    List<List<Integer>> result = new ArrayList();

    queue.addLast(root);
    
    while(!queue.isEmpty()) {
        int queueSize = queue.size();
        List<Integer> levelValues = new ArrayList();

        for(int i = 0; i < queueSize; i++) {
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
