public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        // stores indices; values at these indices are in decreasing order
        java.util.Deque<Integer> deque = new java.util.ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // remove the front index if it has slid out of the window
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // remove smaller values from the back, since they can never be the max
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // once the first full window is formed, the front holds its max
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }
}