class Solution {
    public int trap(int[] height) {
        if (height == null) {
            throw new IllegalArgumentException("The input can't be null");
        }        
        int left = 0;
        int right = height.length - 1;
        int maxLeft = height[left];
        int maxRight = height[right];
        int bucket = 0;
        while (left < right) {
            int leftValue = height[left];
            int rightValue = height[right];

            if (leftValue < maxLeft &&  leftValue < maxRight) {
                int quantity = Math.min(maxLeft, maxRight) - leftValue;
                bucket = bucket + quantity;
            }

            if (rightValue < maxRight && rightValue < maxLeft) {
                int quantity = Math.min(maxLeft, maxRight) - rightValue;
                bucket = bucket + quantity;
            }


            if (leftValue < rightValue) {
                left++;
            } else {
                right--;
            }

            maxLeft = Math.max(maxLeft, leftValue);        
            maxRight = Math.max(maxRight, rightValue);
        }
        return bucket;
    }
}
