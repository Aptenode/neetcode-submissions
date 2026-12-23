class Solution {

/*     
    time: O()
    space: O()


[[1, 2], [3, 1], [4, 3], [5, 4], [2, 5]]                
                 ^

parent = [0 1 2 3 4 5]
rank   = [0 1 0 2 0 0]
          0 1 2 3 4 5

*/

private int[] parent;
private int[] rank;

public int[] findRedundantConnection(int[][] edges) {
	parent = new int[edges.length + 1];
	rank = new int[edges.length + 1];
	for(int i = 1; i <= edges.length; i++) {
		parent[i] = i;
	}    

	for(int[] edge : edges) {
		if(!union(edge[0], edge[1])) {
			return new int[] {edge[0], edge[1]};
		}
	}

	return new int[] {-1};
}


/*
parent = [0 1 1 3 1 5]
             ^	
          0 1 2 3 4 5

*/
private int find(int x) {
	while(parent[x] != x) {
		parent[x] = parent[parent[x]];
		x = parent[x];
	}

	return parent[x];
}

/*

[[1, 2], [3, 1], [4, 3], [5, 4], [2, 5]] 
[[1, 2], [3, 4], [1, 3], [5, 1], [2, 4]]            
                                  ^

parent = [0 1 1 3 3 1]
rank   = [0 2 0 1 0 0]
          0 1 2 3 4 5

*/

private boolean union(int a, int b) {
	int rootA = find(a);
	int rootB = find(b);

	if(rootA == rootB) {
		return false;
	}

	if(rank[rootA] < rank[rootB]) {
		int tmp = rootA;
		rootA = rootB;
		rootB = tmp;
	}
	
	parent[rootB] = rootA;
	
	if(rank[rootA] == rank[rootB]) {
		rank[rootA]++;
	}

	return true;
}

}
