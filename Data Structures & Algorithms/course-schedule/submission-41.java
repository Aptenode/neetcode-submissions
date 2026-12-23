class Solution {
/*     
    time: O(V+E)
    space: O(V+E)

    numCourses = 2, prerequisites = [[0,1],[1,0]] 
    adj=[{0,(1)}{1,(0)}]   
*/
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adjacency = initAdjacency(prerequisites);
        Map<Integer, Boolean> path = new HashMap<>();

        for(int i = 0; i < numCourses; i++) {
            if(dfs(i, path, adjacency)) {
                return false;
            }
        }

        return true;
    }

    /*
        numCourses = 2, prerequisites = [[0,1]] 
        adj=[{0,(1)}]   
        path=[{0,(true)}{0,(true)}]
    */

    private boolean dfs(int node, Map<Integer, Boolean> path, Map<Integer, List<Integer>> adjacency) {
        if(path.containsKey(node)) {
            return path.get(node);
        }


        if(!adjacency.containsKey(node)) {
            return false;
        }

        
        path.put(node, true);

        for(int edge: adjacency.get(node)) {
            if(dfs(edge, path, adjacency)) {
                return true;
            }
        }

        path.put(node, false);
        return false;
    }

    private Map<Integer, List<Integer>> initAdjacency(int[][] prerequisites) {
        Map<Integer, List<Integer>> adjacency = new HashMap<>();

        for(int[] edge : prerequisites) {
            adjacency.putIfAbsent(edge[0], new ArrayList<>());
            adjacency.get(edge[0]).add(edge[1]);
        }

        return adjacency;
    }
}
