class Solution {

/*
I can run through all the array i have to start i at 0 or i at 1 and make it increase two by tow, and at the end i can compare the two sum.
So i can do it iteratively. and so by using a modulo to know when it's odd or even to know which variable increase (two sum), i only have to run one time on each variable
So in terme of complexity it's going to be O(n) where n is the lengths of the input and space: O(1) i'm only going to use primitive variable


[1  1  3  3]
i1 j1  i2 j2
so i1 + i2 = 4
j1+ j2 = 4

So take any of the sum is working

2  9  8  3  6
i1 j1 i2 j2 i3
so i1 + i2 + i3 = 16
j1+ j2 = 12

After Gemini kick my idea to do even/odd

100 1 1 100
L         R
i1 j1  i2 j2
so i1 + i2 = 101
j1+ j2 = 101

I'm thinking of using two pointers, but that doesn't seem to be the right idea.
I'm thinking of the mathetical formula. for the ith house i need to be sure that its ith-1 and ith+1 haven't been rob to selected it.
I need to have a decision tree to generate all the possibilities
For my exemple 100 1 1 100
I know that if I start with 100, i can't use the first 1, so i only have the choice between 1 (the second) and the last 100
On the same for the first 1, i can only take the last 100
For the second 1 i can onlu take the first 100 and for the last 100, i can take the first 100 or the first 1.
On the same pattern than for the climbing staire, i know when i going to pass through the last 100 that i'm going to have the same compute than for the first 100.

And so to when i choose ithHouse, in can take as soon as possible ithHouse+2 or ithHouse-2 if it's not > n or <0
In terme off data structur i have no idea what to choose, i have a guess about recursivity but not sure.

*/
    public int rob(int[] nums) {
        int[] cache = new int[nums.length + 1];
        Arrays.fill(cache, -1);
        return this.dfs(nums, nums.length - 1, cache);
    }

    private int dfs(int[] nums, int index, int[] cache) {
        if (index < 0) {
            return 0;
        }

        if(cache[index] != -1) {
            return cache[index];
        }

        int other = this.dfs(nums, index - 1, cache);
        int rob = this.dfs(nums, index - 2, cache);

        cache[index] = Math.max(other, nums[index] + rob);
        
        return cache[index];
    }


    // public int rob(int[] nums) {
    //     int[] record = new int[1];
    //     return this.dfs(nums, nums.length - 1);
    // }

/*

1  1  3  3
         i1
0  1  2  3

                 3
                 | \
                 1  1
                 
                 3
                 | 
                 1 
                 
                 1
                 |
                 3

                 1
                 | \
                 3  3
                   

*/

//     private int dfs(int[] nums, int index) {
//         if(index < 0) {
//             return 0;
//         } 
//         int other = this.dfs(nums, index - 1);
//         int rob = this.dfs(nums, index - 2);
//         return Math.max(other, nums[index] + rob);
//     }
}
