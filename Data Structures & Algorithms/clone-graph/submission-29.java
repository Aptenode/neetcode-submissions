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

/*
I'm thinking of using a map of Map<Node,Node>. I'm gonna recursively run through the first node, create the new one and add the association in the map. after that i'm gonna run through the Neighbors and construct the edges of each vertex. The stop condition of the recursion is if we find the edge in the map.

time: O(V + E) where V is the number of vertex, and E the number edges, i'm gonna run for each vertex to each verstice's edges.
space: O(V) where V is the number of vertex, and so i'm gonna store each of them. In addition because of the recursion we have in worst case the number of vertex as the number of call in the call stack.
*/

/*
1 <-> 2 <-> 3
1     2 

map=[{1,1'},{2,2'},{3,3'}]

1' <-> 2' <-> 3'

*/

public Node cloneGraph(Node node) {
    if(node == null) {
        return null;
    }

	Map<Node, Node> clones = new HashMap<>();

	return this.dfs(node, clones);
}

private Node dfs(Node node, Map<Node, Node> clones) {
	if(clones.containsKey(node)) {
		return clones.get(node);
	}
	
	Node clone = new Node(node.val);

	clones.put(node, clone);

	for(Node edge: node.neighbors) {
		clone.neighbors.add(this.dfs(edge, clones));
	}

	return clones.get(node);
 
}

}