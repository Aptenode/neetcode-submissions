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
    int pre_idx = 0;
    Map<Integer, Integer> storage = new HashMap<>();
       //storage ={2,0}{1,1}{3,2}{4,3}
public TreeNode buildTree(int[] preorder, int[] inorder) {
    //preorder = [1,2,3,4] 
    //inorder = [2,1,3,4]
            //   0 1 2 3
    //storage ={2,0}{1,1}{3,2}{4,3}
    for(int i = 0; i < inorder.length; i++) {
        storage.put(inorder[i], i);
    }

    return dfs(preorder, 0, inorder.length - 1);
}

    //preorder = [1,2,3,4]  //idx =4
    //inorder = [2,1,3,4]
    //storage ={2,0}{1,1}{3,2}{4,3}

    //2  1  3  4
    //      LM R
    //0  1  2  3
    //(1) 
    //   -> (2)
    //   -> (3)

private TreeNode dfs(int[] preorder, int left, int right) {
    if (left > right) {
        return null;
    }
    int nodeValue = preorder[pre_idx++];
    TreeNode tree = new TreeNode(nodeValue);
    int mid = storage.get(nodeValue);
    tree.left = dfs(preorder, left, mid - 1);
    tree.right = dfs(preorder, mid + 1, right);
    return tree;
}

}
