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
    time: O(V+E)
    space: O(V+E)


               1 <-> 2 <-> 3
                    
                    
map=[{1,1'}{2,2'}{2,2'}]

[[2],[1,3],[2]]
            ^



*/

public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}

	Map<Node, Node> clones = new HashMap<>();

	return this.dfs(node, clones);
}

/*

               1  <-> 2 <-> 3
               ^   
               1' <-  2' <-> 3'
                    
map=[{1,1'}{2,2'}{3,3'}]

[[2],[1,3],[2]]
            ^

*/

private Node dfs(Node node, Map<Node, Node> clones) {
	if(clones.containsKey(node)) {
		return clones.get(node);
	}
	
	Node copy = new Node(node.val);
	clones.put(node, copy);

	for(Node edge : node.neighbors) {
		Node edgeCopy = this.dfs(edge, clones);
		copy.neighbors.add(edgeCopy);
	}

	return clones.get(node);
}

}









