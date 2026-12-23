class Solution {
public int countComponents(int n, int[][] edges) {
    Map<Integer, List<Integer>> nodeEdges = this.getNodeEdges(edges);
    Set<Integer> visited = new HashSet<>();
    int nbComponents = 0;

    for(int i = 0; i < n; i++) {
        if(!visited.contains(i)) {
            nbComponents++;
        }
        this.dfs(nodeEdges, visited, -1, i);
        
    }
    return nbComponents;
}


        //     0
        //    / \
        //   1   2

        //    3
        //    |
        //    4

        //    5

//[{0,(1, 2)},{1,(0)}, {2,(0)}, {3,(4)}, {4,(3)}]
//visited[0,1,2]

private void dfs(Map<Integer, List<Integer>> nodeEdges, Set<Integer> visited, int prevNode, int node) {
    if(visited.contains(node)) {
        return;
    }

    visited.add(node);

    //todo: check for managing alone node

    if(!nodeEdges.containsKey(node)) {
        return;
    } 

    for(int edge : nodeEdges.get(node)) {
        if(edge == prevNode) {
            continue;
        }
        this.dfs(nodeEdges, visited, node, edge);
    }

}


private Map<Integer, List<Integer>> getNodeEdges(int[][] edges) {
    Map<Integer, List<Integer>> nodeEdges = new HashMap<>();

    for(int[] edge: edges) {
        nodeEdges.putIfAbsent(edge[0], new ArrayList<>()); 
        nodeEdges.putIfAbsent(edge[1], new ArrayList<>());
        nodeEdges.get(edge[0]).add(edge[1]);
        nodeEdges.get(edge[1]).add(edge[0]);
    }

    return nodeEdges;

}

}



/* 
I have n nodes, and i have an array of edges
Run from each node and for each save the connection with other nodes in a set for instance.
Because it's an undirecte, that mean, two nodes are connected to each other.
And so at the end of a lap i can check if the size of my set is equal of n if it's not i can increase a counter.

So:

I have to run through my edges, create bidirectionnal map for each nodes, of edges.
run through n nodes.
with a dfs, run through all edges of each node. and identified the previous edges node to avoid infinit loop (continue;) and find a way to count each components.

I think i d'ont have to backtrack when i had to my set, to keep the nodes crossed.
So when i discover a new node from my loop, i have to check if it is in the set, if it's not i have to clear the set increase the counter of component 
and do again the same job

time: O(V + E) where V is the number of vertex and E the number of edges, and so each node I running to each edges of its own
space: O(V + E), recursively if we have a graph look like a linked list we are going to run through each connected node. And we use of a map of list so in wors case is going to store all node and all edges so O(V + E) 


 */