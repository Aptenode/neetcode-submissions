class Solution {
/*     
    time: O()
    space: O()


[[1,2],[1,3],[1,4],[3,4],[4,5]]
                    ^
parA=1
parB=1
parent=[0 1 1 1 1 5]
rank=  [0 1 0 0 0 0]
        0 1 2 3 4 5
*/

private int[] parent;
private int[] rank;

public int[] findRedundantConnection(int[][] edges) {
	this.rank = new int[edges.length + 1];
	initParent(edges);

	for(int[] edge: edges) {
		if(!union(edge[0], edge[1])) {
			return edge;
		}
	}

	return new int[] {-1};

}


/*

*/

private int find(int x) {
	while(parent[x] != x) {
		parent[x] = parent[parent[x]];
		x = parent[x];
	}

	return x;
}

/*
[[1,2],[1,3],[1,4],[3,4],[4,5]]
         ^
parA=1
parB=2
parent=[0 1 1 3 4 5]
rank=  [0 1 0 0 0 0]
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

private void initParent(int[][] edges) {
	this.parent = new int[edges.length + 1];
	
	for(int i = 0; i <= edges.length; i++) {
		parent[i] = i;
	}
}

}
