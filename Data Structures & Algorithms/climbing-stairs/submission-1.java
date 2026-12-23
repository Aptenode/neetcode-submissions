class Solution {



    public int climbStairs(int n) {
        int[] cache = new int[n + 1];
        return this.dfs(n, 0, cache);
    }

//n = 4
/*
                0
              /   \
             +1(1) +2(2)
             / \        /  \
        +1(2)  +2(3) +2(4) +1(3)
        /\        /          \
    +1(3) +2(4) +1(4)        +1(4)
    /
    +1(4)   

I have the feeling that just by doing the +1 path we mathematically have the number of possibilites
*/         

//n = 4
//0 3 2 1 1
//0 1 2 3 4
    private int dfs(int n, int subset, int[] cache) {
        if(subset == n) {
            return 1;
        }
        if (subset > n) {
            return 0;
        }
        if(cache[subset] != 0) {
            return cache[subset];
        }

        int left = this.dfs(n, subset + 1, cache);
        int right = this.dfs(n, subset + 2, cache);

        cache[subset] = left + right;
        return left + right;
    }


/*
I know i have two way to do it , 1+1 or 2+2
And, but i also have to take in consideration that i can mix both during process

so doing it by n / 1 > 0 or n/2 could work if we have 1 to 3 stairs,  but if we have 7 that can work

Using a dfs by doing something like i start from 0 or from n
and each time i check if i can move by two or 1 step

so for 7
I start a 0
i have 2 dfs call
one adding 2 and the other adding 1

I have a returning condition to know i already reach n or 0 depends from where we start.

Tha remain me a challenge where we had two generate all the possibilité from a suite a number to generate a target number by only sum.

And so we could create a tree of possibilities, and have a global counter

                               0
                             /   \
                           +1     +2
                          /  \   /  \
                         +1  +2 +1   +2
                         ...

And so at the end we have to count all the path to have the solution.

in time of complexity i'm thinking of something on:
Time: O(2^n) where n is the target and so in worst we are going to create an tree until we reach the n by doing +1 at each level
Space: O(n) where O(h) is the height of the tree, and in worst case we are going to have recursively the height of the tree in call stack if we use only +1.


*/

}
