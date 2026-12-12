public class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int best = 0;
        // stores indices of bars with increasing heights
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            // a height of 0 at the end forces every remaining bar to be processed
            int current = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() && heights[stack.peek()] >= current) {
                int height = heights[stack.pop()];
                // the rectangle extends left to the bar below it in the stack
                int left = stack.isEmpty() ? -1 : stack.peek();
                int width = i - left - 1;
                best = Math.max(best, height * width);
            }

            stack.push(i);
        }

        return best;
    }
}
