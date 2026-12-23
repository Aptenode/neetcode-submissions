class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> nodeEdges = getEdges(edges);
        Set<Integer> path = new HashSet<>();

        if (!dfs(0, -1, path, nodeEdges)) {
            return false;
        }
        return n == path.size();
    }

    //       0
    //      /
    //     1
    //   / | \
    //  4  2 -3
    //  false
    //path: 0,1,4,2,3
    //prev:0
    //map:{[0,(1)], [1,(0,4,2,3)], [2,(1,3)]}
    private boolean dfs(int node, int prev, Set<Integer> path, Map<Integer, List<Integer>> nodeEdges) {
        if(path.contains(node)) {
            return false;
        }

        path.add(node);
        if (!nodeEdges.containsKey(node)) {
            return true;
        }
        
        for(int edge : nodeEdges.get(node)) {
            if(edge == prev) {
                continue;
            }
            if(!dfs(edge, node, path, nodeEdges)) {
                return false;
            }
        }

        return true;
    }



    private Map<Integer, List<Integer>> getEdges(int[][] edges) {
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




    //       0
    //      /
    //     1
    //   / | \
    //  4  2 -3
    //  false
    //path: 0 1 4 2 3

// I'm thinking of using a map Integer,List<Integer> to store a liste of edge for a node.
// I could run from 0 to n - 1, and use a set to know the path of the tree that It run through
//If i have two time the same node in path at different level of the tree it's not a valid tree
// Doing it with dfs and backtracking can work, i think of BFS i don't know why.
// The key is to be able to know at what level in the tree a node is find in a path.
//i can't use a counter to know how many level i have in the tree, without running it a couple of time it's not possible
//So if i create a map first i have my edges
//I do a loop to create node from 0 to n-1
//I call a dfs function, that recursively create from the map each subnode of my current one.
//how can i be sure, that a subnode at threshold one, is not a subnot to another subnode at treshold 3 for instance
//using a set with a backtracking is not working because i loose track of the path  
// And if i don't remove from my set to keep my path, and so when i'm going to discover a new subnode, i check if it had already been in a previous path
// And so if i'm able to create all the tree without trouble when i discover a new node (not in the set) i return true
