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

/*     
   serialize time: O(N)
   serialize space: O(H)


             1
           /   \
          2     3
               / \
              4   5


1,2,3,N,N,4,5
            ^

1


   serialize time: O(N)
   serialize space: O(H)

*/

private final String SEPARATOR = ",";
private final String NULL_VALUE = "N";


// Encodes a tree to a single string.
public String serialize(TreeNode root) {
	StringBuilder builder = new StringBuilder();
	dfsSerialize(root, builder);
		
	return builder.toString();
}

/*
             1
           /   \
          2     3
               / \
              4   5

builder="1,2,N,N,3,4,N,N,5,N,N"
*/

private void dfsSerialize(TreeNode node, StringBuilder builder) {
	if(node == null) {
		builder.append(NULL_VALUE);
		builder.append(SEPARATOR);
		return;
	}
	int value = node.val;
	
	builder.append(String.valueOf(value));
	builder.append(SEPARATOR);
	
	dfsSerialize(node.left, builder);
	dfsSerialize(node.right, builder);
}

// Decodes your encoded data to tree.




public TreeNode deserialize(String data) {
    String[] nodes = data.split(SEPARATOR);
    return dfsDeserialize(nodes, new int[1]);
}

/*
             1
           /   \
          2     3
               / \
              4   5

builder="1,2,N,N,3,4,N,N,5,N,N"
         ^
nodes=[1][2][N][N][3][4][N][N][5][N][N]
                      ^
       0  1  2  3  4  5  6  7  8  9 10
index = 5;


                   1
                 /   \
                2     3
               / \   / \
              N   N 4
*/

private TreeNode dfsDeserialize(String[] data, int[] index) {
	String nodeValue = data[index[0]++];
	
	if(NULL_VALUE.equals(nodeValue)) {
		return null;
	}
	
	TreeNode node = new TreeNode(Integer.parseInt(nodeValue));
	
	node.left = dfsDeserialize(data, index);
	node.right = dfsDeserialize(data, index);

	return node;
}

}






