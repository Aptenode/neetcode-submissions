class Solution {
/*     
    time: O()
    space: O()



    1,2,0,1,0
    1,2,1,0,1
            ^
    0 1 2 3 4
max=3;

*/
    public boolean canJump(int[] nums) {
        int max = 0;
        for(int i = 0; i < nums.length; i++) {
            if(i > max) {
                return false;
            }
            max = Math.max(max, nums[i] + i);
        } 

        return true;
    }
}
