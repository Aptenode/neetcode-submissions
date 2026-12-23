class Solution {

    /*
    I'm thinking of decision tree, with backtracking
    I'm thinking of using an index, an try to create all the possibilities through the input array

    [2,4,-3,5]
     ^
                          /         \
                         []         [2]
                       /    \      /   \
                     []     [4]   [2]  [2,4]


        By doint that with no optimization i'm gonna have in term of complexity:

        time: O(2^n) where n is the length of the input
        space: O(n) we are going to have the height of the tree as call in the call stack so in worst case where the tree look like a linked list we are going to have n call in the call stack

        I have to use a record variable, to be thread sage has to be an int[] update each new record is founded.



        I can think of a better way with DP and Bottom up approach using cache and so move with pointer to compute each node by checking if dp[i] = Math.max(num[i], num[i] *dp[i - 1]) and start i at 1.
        reducin the complexity to time: O(n) and space O(n)
        The ultimate optimization could be to use only primitive variable, reducing the space complexity to O(1)
        dp[i] = Math.max(num[i], num[i] *dp[i - 1])
           2  4 -3  5
                 ^
      min  2  4  0  0
      max  2  8  0  0
           0  1  2  4

    num1=-12
    num2=-24
    min=-24
    max=-12
    */

    public int maxProduct(int[] nums) {

        int[] minValue = new int[nums.length];
        int[] maxValue = new int[nums.length];

        minValue[0] = nums[0];
        maxValue[0] = nums[0];
        int globalRecord = nums[0];

        for(int i = 1; i < nums.length; i++) {
            int num1 = minValue[i - 1] * nums[i];
            int num2 = maxValue[i - 1] * nums[i];
            int max = Math.max(num1, num2);
            int min = Math.min(num1, num2);

            minValue[i] = Math.min(min, nums[i]);
            maxValue[i] = Math.max(max, nums[i]);
            globalRecord = Math.max(globalRecord, maxValue[i]);
        }

        return globalRecord;
    }
}












