
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        // Prefix arithmetic subarray lengths
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] ==
                nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;

        // Suffix arithmetic subarray lengths
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] ==
                nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Replace first or last element
        int max = Math.max(
            right[1] + 1,
            left[n - 2] + 1
        );

        for (int i = 1; i < n - 1; i++) {

            // Extend left or right independently
            max = Math.max(max, left[i - 1] + 1);
            max = Math.max(max, right[i + 1] + 1);

            int diff = nums[i + 1] - nums[i - 1];

            // Replacement must be an integer
            if (diff % 2 != 0) {
                continue;
            }

            int d = diff / 2;

            int l = 1;
            int r = 1;

            // Check compatibility with left side
            if (i >= 2 &&
                nums[i - 1] - nums[i - 2] == d) {

                l = left[i - 1];
            }

            // Check compatibility with right side
            if (i + 2 < n &&
                nums[i + 2] - nums[i + 1] == d) {

                r = right[i + 1];
            }

            // Merge both sides with replaced element
            max = Math.max(max, l + 1 + r);
        }

        return max;
    }
}
