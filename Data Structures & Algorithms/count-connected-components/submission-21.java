class Solution {


/*

time: 0(V+E), where V is the number of vertex, and E the number of edges, we have to run through each of them to count the number of component.
space: O(V + E), in worst case if the graph look like a linked list, we are going to have the heigh of the tree, corresponding to the number of vertex, in the call stack and so O(h) => O(n) => O(V). But we are going to store relationships in a map, so it's going to be O(V + E), plus a Set that is going to store all the vertex, O(V) + O(V) + O(V + E) => O(V + E)



*/



/*


[0,1],[1,2],[3,4]

{0, (1)}{1, (0,2)}{2, (1)}{3, (4)}{4, (3)}

n=5
*/
public int countComponents(int n, int[][] edges) {
	Map<Integer, List<Integer>> adjency = this.initAdjencyList(edges);
	Set<Integer> path = new HashSet<>();
	int counter = 0;
	
	for(int i = 0; i < n; i++) {
		if(!path.contains(i)) {
			this.dfs(adjency, path, i);
			counter++;
		}
	}

	return counter;
}

/*


[0,1],[1,2],[3,4]

{0, (1)}{1, (0,2)}{2, (1)}{3, (4)}{4, (3)}
 1
n=5

path=[0]
*/

private void dfs(Map<Integer, List<Integer>> adjency, Set<Integer> path, int node) {
	if(path.contains(node)) {
		return;
	}
	
	path.add(node);
	if (!adjency.containsKey(node)) {
		return;
	}


	for(int edge : adjency.get(node)) {
		this.dfs(adjency, path, edge);
	}
}

/*

[0,1],[1,2],[3,4]

{0, (1)}{1, (0,2)}{2, (1)}{3, (4)}{4, (3)}


    

*/
private Map<Integer, List<Integer>> initAdjencyList(int[][] edges) {
	Map<Integer, List<Integer>> adjency = new HashMap<>();

	for(int[] edge : edges) {
		adjency.putIfAbsent(edge[0], new ArrayList<>());
		adjency.putIfAbsent(edge[1], new ArrayList<>());
		adjency.get(edge[0]).add(edge[1]);
		adjency.get(edge[1]).add(edge[0]);
	}
    return adjency;

}


}
