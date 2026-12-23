class Solution {
/*     
    time: O(nlogn)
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
    // public int missingNumber(int[] nums) {
    //     Arrays.sort(nums);
    //     int counter = 0;
    //     for(int i = 0; i < nums.length; i++) {
    //         if(nums[i] != counter) {
    //             return i;
    //         }
    //         counter++;
    //     }
    //     return nums.length;
    // }

    /*
        Another approach consists of recycling the input as an hashSet

        0,1,2,3,4,5,6,7,9
                        ^            
        0 1 2 3 4 5 6 7 8
target=7
tmp=0
    */

    public int missingNumber(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            while(nums[i] < nums.length && nums[i] != i) {
                int target = nums[i];
                int tmp = nums[target];
                nums[target] = target;
                nums[i] = tmp;
            }
        }

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != i) {
                return i;
            }
        }

        return nums.length;
    }



}
