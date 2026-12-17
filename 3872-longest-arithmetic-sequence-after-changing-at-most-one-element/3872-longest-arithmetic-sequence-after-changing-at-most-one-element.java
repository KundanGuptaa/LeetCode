class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int maxLen = 2;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            maxLen = Math.max(maxLen, left[i]);
        }
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                maxLen = Math.max(maxLen, left[i - 1] + 1);
            }
            if (i < n - 1) {
                maxLen = Math.max(maxLen, right[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                long totalDiff = (long) nums[i + 1] - nums[i - 1];
                if (totalDiff % 2 == 0) {
                    long step = totalDiff / 2;

                    int leftCount = 1;
                    if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == step) {
                        leftCount = left[i - 1];
                    }
                    int rightCount = 1;
                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == step) {
                        rightCount = right[i + 1];
                    }
                    maxLen = Math.max(maxLen, leftCount + 1 + rightCount);
                }
            }
        }
        return maxLen;
    }
}