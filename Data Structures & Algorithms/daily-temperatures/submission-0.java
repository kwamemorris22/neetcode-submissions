public class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        // stores indices of days still waiting for a warmer day
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // today is warmer than every waiting day on top of the stack
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prev = stack.pop();
                result[prev] = i - prev;
            }
            stack.push(i);
        }

        return result;
    }
}