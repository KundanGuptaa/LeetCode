class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayExtremes(nums, true) - sumSubarrayExtremes(nums, false);
    }

    private long sumSubarrayExtremes(int[] nums, boolean findMax) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>(n);
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && shouldPop(nums, stack.peek(), i, findMax)) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                total += (long) nums[mid] * count;
            }
            stack.push(i);
        }
        return total;
    }

    private boolean shouldPop(int[] nums, int stackTop, int currIdx, boolean findMax) {
        if (currIdx == nums.length) {
            return true;
        }
        return findMax
                ? nums[stackTop] <= nums[currIdx]
                : nums[stackTop] >= nums[currIdx];
    }
}