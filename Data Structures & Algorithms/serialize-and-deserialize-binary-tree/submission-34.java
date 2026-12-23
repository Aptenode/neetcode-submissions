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

// Encodes a tree to a single string.

/*
time: O(n) where n is the number of node of the tree, we have to run through each of them.
space: O(n), O(h) is the height of the tree and in worst case if the tree look like an linked list, we are going to have the height of the tree in the call stack because we running through it recursively.

*/

private final static String NULL_VALUE = "N";
private final static String SEPARATOR = ",";

public String serialize(TreeNode root) {
	StringBuilder result = new StringBuilder();

	this.dfs(root, result);

    return result.toString();
}



/*

                           1
                         /   \
                        2     3
                             / \
                            4   5

res = 1,2,N,N,3,4,N,N,5,N,N,


*/

private void dfs(TreeNode root, StringBuilder build) {
	if(root == null) {
		build.append(NULL_VALUE);
		build.append(SEPARATOR);
		return;
	}

	build.append(String.valueOf(root.val));
	build.append(SEPARATOR);

	this.dfs(root.left, build);
	this.dfs(root.right, build);

}

// Decodes your encoded data to tree.


/*
time: O(n) where n is the length of the string. To be more specifi, it's going to be n/2 corresponding of the number of node in our tree, because each not is separated with and SEPARATOR character.

space: O(n), O(h) is the height of the tree that we are going to construct from the string. and in worst case if the tree look like an linked list, we are going to have the height of the tree in the call stack because we running through it recursively.

*/


/*

                           1
                         /   \
                        2     3
                             / \
                            4   5

res = 1,2,N,N,3,4,N,N,5,N,N,


*/


public TreeNode deserialize(String data) {
	
	int[] index = new int[1];
	String[] nodes = data.split(SEPARATOR);
	
    return this.dfs2(nodes, index);
}

/*

                           1
                         /   \
                        2     3
                             / \
                            4   5

res = [1,2,N,N,3,4,N,N,5,N,N]
       0 1 2 3 4 5 6 7 8 9 10
               ^
counter = 2

                           1
                         /   \
                        2     3
                             / \
                            4   5

*/

private TreeNode dfs2(String[] nodes, int[] storage) {
	int index = storage[0]++;
	if(index >= nodes.length || nodes[index].equals(NULL_VALUE)) {
		return null;
	}

	int currentVal = Integer.valueOf(nodes[index]);

	TreeNode current = new TreeNode(currentVal);

	current.left = this.dfs2(nodes, storage);
	current.right = this.dfs2(nodes, storage);


	return current;

}
}