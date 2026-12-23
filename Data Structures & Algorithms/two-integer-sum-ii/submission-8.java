class Solution {
/*     
    time: O(n)
    space: O(1)

    numbers = [1,2,3,4], target = 3
               L     R
               0 1 2 3
    5
*/
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while(left < right) {
            int sum = numbers[left] + numbers[right];
            if(sum == target) {
                return new int[] {left + 1, right + 1};
            } else if(sum < target) {
                left++;
            } else {
                right--;
            }
        }   

        return new int[] {-1};
    }
}
