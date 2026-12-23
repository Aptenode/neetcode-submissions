class Solution {
/*     
    time: O(n)
    space: O(1)

    I'm thinking of using an linear apparoch or N^2 approach.
    I could also think of sorting the input.
    1,2,3
    0
    I thinking of sorting the input
    I can basically start init an counter = 0
    if nums[i] !=  counter, i can return the value instantly

 0,1,2,3
 0,2
   ^

counter=1
*/
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int counter = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != counter) {
                return i;
            }
            counter++;
        }
        return nums.length;
    }
}
