class Solution {
/*     
    time: O(nlogn)
    space: O(n)

     [[1,2],[4,5],[6,7][8,9]]
                                   ^
        0     1     2     3    4
pS=6
pE=7
cS=
cE=

[[1,2][3,5][6,7]]
*/

    private final int START = 0;
    private final int END = 1;

    public int[][] merge(int[][] intervals) {
        if(intervals.length == 1) {
            return intervals;
        }
        List<int[]> mergedIntervals = new ArrayList<>();

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[START], b[START]));

        int previousStart = intervals[0][START];
        int previousEnd = intervals[0][END];

        for(int i = 1; i < intervals.length; i++) {
            int currentStart = intervals[i][START];
            int currentEnd = intervals[i][END];

            if(previousEnd >= currentStart) {
                previousEnd = Math.max(previousEnd, currentEnd);
            } else {
                mergedIntervals.add(new int[] {previousStart, previousEnd});
                previousStart = currentStart;
                previousEnd = currentEnd;
            }
        }

        mergedIntervals.add(new int[] {previousStart, previousEnd});

        return mergedIntervals.toArray(new int[mergedIntervals.size()][]);
    }
}
