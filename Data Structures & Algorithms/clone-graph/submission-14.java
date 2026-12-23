/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}
	Map<Node, Node> clones = new HashMap<>();
	clones.put(node, new Node(node.val));

	this.dfs(node, clones);

	return clones.get(node);
}

//         2
//        / \
//	 1   3


//{1,1'}{2,2'}{3,3'}

//         2'
//        / \
//	 1'  3'

private void dfs(Node node, Map<Node, Node> clones) {
	for(Node neighbor : node.neighbors) {
		if (!clones.containsKey(neighbor)) {
			clones.put(neighbor, new Node(neighbor.val));
			this.dfs(neighbor, clones);
		}
		clones.get(node).neighbors.add(clones.get(neighbor));
	}
}

}