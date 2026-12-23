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

public class Codec {

    private final static String NULL_VALUE = "N";
    private final static String SEPARATOR = ",";
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder builder = new StringBuilder();
        this.dfs(root, builder);
        return builder.toString();
    }
    //1,2,3,null,null,4,5
    //1,2,N,N,3,4,N,N,5,N,N
    private void dfs(TreeNode root, StringBuilder builder) {
        if (root == null) {
            builder.append(NULL_VALUE).append(SEPARATOR);
            return;
        }

        builder.append(String.valueOf(root.val)).append(SEPARATOR);
        dfs(root.left, builder);
        dfs(root.right, builder);
    }



    //1,2,3,null,null,4,5
    //1,2,N,N,3,4,N,N,5,N,N
    //^
    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] rawNode = data.split(",");
        int[] storage = new int[1];
        return this.dfs2(rawNode, storage);
    }

    private TreeNode dfs2(String[] rawNode, int[] storage) {
        int index = storage[0]++;
        if (rawNode[index].equals(NULL_VALUE)) {
            return null;
        }
        int nodeValue = Integer.valueOf(rawNode[index]);
        TreeNode root = new TreeNode(nodeValue);
        root.left = dfs2(rawNode, storage);
        root.right = dfs2(rawNode, storage);
        
        return root;
    }
}
