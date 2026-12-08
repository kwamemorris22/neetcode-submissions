public class MinStack {
    private java.util.Deque<Integer> stack;
    private java.util.Deque<Integer> minStack;

    public MinStack() {
        stack = new java.util.ArrayDeque<>();
        minStack = new java.util.ArrayDeque<>();
    }

    public void push(int val) {
        stack.push(val);

        // the new minimum is the smaller of val and the previous minimum
        if (minStack.isEmpty()) {
            minStack.push(val);
        } else {
            minStack.push(Math.min(val, minStack.peek()));
        }
    }

    public void pop() {
        stack.pop();
        minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}