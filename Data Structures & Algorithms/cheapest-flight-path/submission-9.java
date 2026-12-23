class Solution {
/*     
    time: O(V+E * (K+1))
    space: O(V+E)

    N=100

    Mean backtracking is forbidden
    Weighted graph with source and destination
    I'm thinking of using dijkstra with an Set and minheap, but we have an additional constraint the k stop max.
    So i have to use an BFS traversal levelbylevel with minCost array instead.
    create adjacency list.
    add source in deque.
    init an global counter 
    run handle traversal until deque is not empty an k stop max.



*/

    private final static int SOURCE = 0;
    private final static int TARGET = 1; 
    private final static int COST = 2;

    private final static int NODE_VALUE = 0; 
    private final static int NODE_COST = 1;

    /*
    Input: n = 4, flights = [[0,1,200],[1,2,100],[1,3,300],[2,3,100]], src = 0, dst = 3, k = 1

        adj=[{0,[(1, 200)]},{1,[(2, 100), (3, 300)]},{2,[(3, 100)]}]

        deque=[(2,300)(3,500)]
        k=-1
        minCost= [ .  , 200  ,  300  , 500]
                   0     1      2     3
    
    */

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);

        Map<Integer, List<int[]>> adjacency = initAdjacency(flights);

        Deque<int[]> deque = new ArrayDeque<>();
        deque.addLast(new int[] {src, 0});

        while(!deque.isEmpty() && k >= 0) {
            int snapshot = deque.size();
            k--;
            for(int i = 0; i < snapshot; i++) {
               
                int[] element = deque.removeFirst();
                int nodeValue = element[NODE_VALUE];
                int nodeCost = element[NODE_COST];

                if(!adjacency.containsKey(nodeValue)) {
                    continue;
                }

                for(int[] edge : adjacency.get(nodeValue)) {
                    int edgeValue = edge[NODE_VALUE];
                    int edgeCost = edge[NODE_COST];
                    int cost = nodeCost + edgeCost;
                    if(cost < minCost[edgeValue]) {
                        minCost[edgeValue] = cost;
                        deque.addLast(new int[] {edgeValue, cost});
                    }
                }

            }
        }

        if(minCost[dst] == Integer.MAX_VALUE) {
            return -1;
        }

        return minCost[dst];
    }

    private Map<Integer, List<int[]>> initAdjacency(int[][] flights) {
        Map<Integer, List<int[]>> adjacency = new HashMap<>();

        for(int[] flight: flights) {
            adjacency.putIfAbsent(flight[SOURCE], new ArrayList<>());
            adjacency.get(flight[SOURCE]).add(new int[] {flight[TARGET], flight[COST]});
        }

        return adjacency;
    } 
}
