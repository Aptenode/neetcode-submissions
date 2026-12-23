class Solution {
/*     
    time: O(n)
    space: O(n)


    [[1,2],[1,3],[3,4],[2,4]]
                        ^

parent=[0 1 2 3 4]
rank  =[0 1 0 0 0]
        0 1 2 3 4

*/

    private int[] parent;
    private int[] rank;
    public int[] findRedundantConnection(int[][] edges) {
        initParent(edges);
        rank = new int[edges.length + 1];

        for(int[] edge : edges) {
            if(!union(edge[0], edge[1])) {
                return edge;
            }
        }
        return new int[] {-1};
    }

/*
    [[1,2],[1,3],[3,4],[2,4]]
                        ^

parent=[0 1 1 1 4]
rank  =[0 1 0 0 0]
        0 1 2 3 4
*/

    private int find(int x) {
        while(parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }


/*
    [[1,2],[1,3],[3,4],[2,4]]
                        ^

parent=[0 1 1 1 1]
rank  =[0 1 0 0 0]
        0 1 2 3 4
*/

    private boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB) {
            return false;
        }

        if(rank[rootA] < rank[rootB]) {
            int tmp = rank[rootA];
            rank[rootA] = rank[rootB];
            rank[rootB] = tmp;
        }

        parent[rootB] = rootA;

        if(rank[rootA] == rank[rootB]) {
            rank[rootA]++;
        }

        return true;
    }

    private void initParent(int[][] edges) {
        parent = new int[edges.length + 1];

        for(int i = 0; i <= edges.length; i++) {
            parent[i] = i;
        }
    }
}
