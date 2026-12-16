class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int normal = 1;
        int changed = 1;
        int prevNormal = 0;
        int max = 1;

        for (int i = 1; i < n; i++) {
            int nextNormal = 1;

            // Replace the previous element
            int nextChanged = 2;

            // Extend existing subarrays
            if (nums[i] >= nums[i - 1]) {
                nextNormal = normal + 1;
                nextChanged = Math.max(nextChanged, changed + 1);
            }

            // Replace nums[i-1] to connect both sides
            if (i >= 2 && nums[i - 2] <= nums[i]) {
                nextChanged = Math.max(nextChanged, prevNormal + 2);
            }

            // Replace the current element
            max = Math.max(max, normal + 1);

            prevNormal = normal;
            normal = nextNormal;
            changed = nextChanged;

            max = Math.max(max, changed);
        }

        return max;
    }
}