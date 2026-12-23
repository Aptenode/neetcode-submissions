class Solution {

    private int count = 0;
    private int[] parent;
    private int[] rank;

    public int[] findRedundantConnection(int[][] edges) {
        this.count = edges.length + 1;
        this.parent = new int[this.count];
        this.rank = new int[this.count];

        for(int i = 0; i < this.count; i++) {
            this.parent[i] = i;
        }

        for(int[] edge: edges) {
            if(!union(edge[0],edge[1])) {
                return new int[] {edge[0], edge[1]};
            }

        }
        return new int[] {-1};
    }

    private int find(int x) {
        while(this.parent[x] != x) {
            this.parent[x] = this.parent[this.parent[x]];
            x = this.parent[x];
        }
        
        return x;
    }

        /*
            [[1,2],[1,3],[3,4],[2,4]]
                          ^
    rootA=1
    rootB=4
    count = 1
    parent= [.  1  1  1  1]
    rank  = [0  1  0  0  0]
             0  1  2  3  4
    */

    private boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB) {
            return false;
        }

        if(this.rank[rootA] < this.rank[rootB]) {
            int tmp = rootA;
            rootA = rootB;
            rootB = tmp;
        }
        parent[rootB] = rootA;
        
        if(rank[rootA] == rank[rootB]) {
            rank[rootA]++;
        }
        this.count--;

        return true;
    }
}
