class Solution {
/*     
    time: O(n)
    space: O(1)

N=10 000
1. use an set and first duplicate return it= Forbidden
   time: O(n)
    space: O(n)

Use Cyclic sot by swapping values based on index = Forbidden
    time: O(n)
    space: O(1)

I have to use Fast and slow pointers.

[1,2,3,2,2]
   s
     f
       s2 
 0 1 2 3 4

*/
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;

        while(true) {
            slow = nums[slow];
            fast = nums[nums[fast]];
            if(fast == slow) {
                break;
            }
        }

        int slow2 = 0;
        while(true) {
            slow = nums[slow];
            slow2 = nums[slow2];
            if(slow == slow2) {
                return slow;
            }
        }

        
    }
}
