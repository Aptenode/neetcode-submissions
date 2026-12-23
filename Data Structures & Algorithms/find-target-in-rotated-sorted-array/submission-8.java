class Solution {
public int search(int[] nums, int target) {


    //6  1  2  3  4  5
    //L     M        R

    int left = 0;
    int right = nums.length - 1;
    int mid = 0;


    //6  1  2  3  4  5  // target = 1
    //LM R                      
    //0  1  2  3  4  5

    while(left <= right) {
        mid = (right - left) / 2 + left; 
        if (nums[mid] == target) {
            return mid;
        }

        if (nums[left] <= nums[mid]) {
            if ( target >= nums[left] && target <= nums[mid]) {
                right = mid;
            } else {
                left = mid + 1;
            }

        } else {
            if (target >= nums[mid] && target <= nums[right]) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }


    }

    return -1;
}
}
