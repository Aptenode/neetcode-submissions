class Solution {

/*     
    time: O()
    space: O()


*/

    private final int SOURCE = 0;
    private final int TARGET = 1;
    private final int WEIGHT = 2;

    
    private final int NODE_VALUE = 0;
    private final int NODE_WEIGHT = 1;


    /*
    n = 4, flights = [[0,1,200],[1,2,100],[1,3,300],[2,3,100]], 
    src = 0, dst = 3, k = 1

        adj=[{0,(1,200)}{1,[(2,100)(3,300)]}{2,(3,100)}]
        minCost[0 200 . . .]
                0 1   2 3 4
        stop = 1;
        heap=[(2,)]
    */

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Deque<int[]> deque = new ArrayDeque<>();
        Map<Integer, List<int[]>> adjacency = initAdjacency(flights);
        
        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);
        
        int nbStops = 0;
        minCost[src] = 0;
        deque.addLast(new int[] {src, 0});


        while(!deque.isEmpty() && nbStops <= k) {
            int snapshot = deque.size(); 
            for(int i = 0; i < snapshot; i++) {
                int[] element = deque.removeFirst();
                int nodeValue = element[NODE_VALUE];
                int nodeWeight = element[NODE_WEIGHT];

                if(!adjacency.containsKey(nodeValue)) {
                    continue;
                }

                for(int[] edge: adjacency.get(nodeValue)) {
                    int edgeValue = edge[NODE_VALUE];
                    int edgeWeight = edge[NODE_WEIGHT];
                    int newCost = nodeWeight + edgeWeight;
                    
                    if(newCost < minCost[edgeValue]) {
                        minCost[edgeValue] = newCost;
                        deque.addLast(new int[] {edgeValue, newCost});
                    }
                }
            }
            
            nbStops++;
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
            adjacency.get(flight[SOURCE]).add(new int[] {flight[TARGET], flight[WEIGHT]});
        }

        return adjacency;
    }
}
