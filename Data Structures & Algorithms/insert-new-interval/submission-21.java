class Solution {

/*     
    time: O(n)
    space: O(n)

    [[1,3],[4,6]]  newInterval = [2,5]
      ^
    [[1,2],[3,5],[9,10][11,12]], newInterval =
                         ^ 
*/

    private static final int START = 0;
    private static final int END = 1;

    public int[][] insert(int[][] intervals, int[] newInterval) {
        if(intervals.length == 0) {
            return new int[][] {newInterval};
        }

        List<int[]> result = new ArrayList<>();

        for(int[] interval: intervals) {
            int currentStart = interval[START];
            int currentEnd = interval[END];
            if(newInterval == null || currentEnd < newInterval[START]) {
                result.add(interval);
            } else if(newInterval[START] < currentStart && newInterval[END] < currentStart) {
                result.add(newInterval);
                result.add(interval);
                newInterval = null;
            } else {
                newInterval[START] = Math.min(currentStart, newInterval[START]);
                newInterval[END] = Math.max(currentEnd, newInterval[END]);
            }
        }

        if(newInterval != null) {
            result.add(newInterval);
        }
        

        return result.toArray(new int[result.size()][]);
    }
}
