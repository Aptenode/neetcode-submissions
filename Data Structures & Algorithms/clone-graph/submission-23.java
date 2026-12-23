class Solution {
public Node cloneGraph(Node node) {
	if(node == null) {
		return null;
	}

	Map<Node, Node> registry = new HashMap<>();

	return this.dfs(node, registry);
}

private Node dfs(Node oldNode, Map<Node, Node> registry) {
	if(registry.containsKey(oldNode)) {
		return registry.get(oldNode);
	}
	Node clone = new Node(oldNode.val);
	registry.put(oldNode, clone);

	for(Node oldEdge: oldNode.neighbors) {
		Node newEdge = this.dfs(oldEdge, registry);
		clone.neighbors.add(newEdge);
	}	

	return clone;
}


}