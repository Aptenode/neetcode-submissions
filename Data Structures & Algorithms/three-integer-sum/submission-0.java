class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        if (nums == null) {
            throw new IllegalArgumentException("The input can't be null");
        }
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for (int first = 0; first < nums.length; first++) {
            if (first > 0 && nums[first] == nums[first - 1]) {
                continue;
            }
            int third = nums.length - 1;
            int second = first + 1;
            while (second < third) {
                int sum = nums[first] + nums[second] + nums[third];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[first], nums[second], nums[third]));
                    while (second < third && nums[second] == nums[second + 1]) {
                        second++;
                    }
                    while (second < third && nums[third] == nums[third - 1]) {
                        third--;
                    }
                    second++;
                    third--;
                } else if (sum < 0) {
                    second++;
                } else if (sum > 0) {
                    third--;
                }
            }
        }
        return res;
    }
}
