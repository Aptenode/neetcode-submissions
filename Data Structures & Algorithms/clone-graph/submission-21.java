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
//   1 <-> 2 <-> 3
//   1     1
//   1+ <-> 2+ <-> 3+
//   clone=[{1,(1+)}, {2,(2+)},  {3,(3+)}]



private void dfs(Node node, Map<Node, Node> clones) {
    for(Node edge: node.neighbors) {
        if(!clones.containsKey(edge)) {
            clones.put(edge, new Node(edge.val));
            this.dfs(edge, clones);
        }
        clones.get(node).neighbors.add(clones.get(edge));
    }
}


















// public Node cloneGraph(Node node) {
// 	if(node == null) {
// 		return null;
// 	}

// 	Deque<Node> deque = new ArrayDeque<>();
// 	Map<Node, Node> clone = new HashMap<>();

// 	clone.put(node, new Node(node.val));
// 	deque.addLast(node);


// 	while(!deque.isEmpty()) {
// 		Node current = deque.removeFirst();

// 		for(Node edge: current.neighbors) {
// 			if(!clone.containsKey(edge)) {
// 				deque.addLast(edge);
// 				clone.put(edge, new Node(edge.val));
// 			}
// 			clone.get(current).neighbors.add(clone.get(edge));
// 		}
// 	}
//     return clone.get(node);
// }
}