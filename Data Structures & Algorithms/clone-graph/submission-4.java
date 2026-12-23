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
    if (node == null) {
        return null;
    }

    Map<Node,Node> clones = new HashMap<>();
    clones.put(node, new Node(node.val));

    this.dfs(node, clones);

    return clones.get(node);
}

private void dfs(Node node,  Map<Node,Node> clones) {   
    for(Node neighbor : node.neighbors) {
        if (!clones.containsKey(neighbor)) {
            clones.put(neighbor, new Node(neighbor.val));
            dfs(neighbor, clones);
        }
        clones.get(node).neighbors.add(clones.get(neighbor));
    }
}


































// public Node cloneGraph(Node node) {
//     if(node == null) {
//         return null;
//     }

//     Map<Node, Node> visited = new HashMap<>();
//     Deque<Node> deque = new ArrayDeque<>();
// //[2],[1,3],[2]
// // 1 <-> 2 <-> 3
// // 1n <-> 2n -> 3n
// // {3}
// // {1,1n}{2,2n}     
//     deque.addLast(node);
//     visited.put(node, new Node(node.val));
//     while(!deque.isEmpty()) {
//         Node current = deque.removeFirst();
//         for(Node neighbor : current.neighbors) {
//             if(!visited.containsKey(neighbor)) {
//                 visited.put(neighbor, new Node(neighbor.val));
//                 deque.addLast(neighbor);
//             }
//             visited.get(current).neighbors.add(visited.get(neighbor));
//         }

//     }


//     return visited.get(node);
// }
}