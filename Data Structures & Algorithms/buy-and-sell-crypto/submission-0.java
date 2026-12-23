class Solution {

    // Pattern Sliding window
    // Time complexity: O(n) because i gonna go through each value of my array one time.
    // Space complexity: O(1) because only basic and fixe variable 
    public int maxProfit(int[] prices) {
        if (prices == null) {
            return 0;
        }

        int maxProfit = 0;
        int bestBuying = Integer.MAX_VALUE;

        for (int currentValue: prices) {

            if (currentValue < bestBuying) {
                bestBuying = currentValue;
            } else if (maxProfit < currentValue - bestBuying) {
                maxProfit = currentValue - bestBuying;
            }
            
        }
        return maxProfit;
    }
}
