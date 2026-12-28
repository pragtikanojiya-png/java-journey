
import java.util.Stack;

class MinStack {

    Stack<Integer> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();

    // Insert element
    public void push(int val) {
        stack.push(val);

        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val);
        }
    }

    // Remove top element
    public void pop() {
        if (stack.peek().equals(minStack.peek())) {
            minStack.pop();
        }

        stack.pop();
    }

    // Return top element
    public int top() {
        return stack.peek();
    }

    // Return minimum element
    public int getMin() {
        return minStack.peek();
    }
}

public class LeetCode155 {
    public static void main(String[] args) {

        MinStack obj = new MinStack();

        obj.push(5);
        obj.push(3);
        obj.push(7);
        obj.push(2);

        System.out.println("Minimum: " + obj.getMin());

        obj.pop();

        System.out.println("Top element: " + obj.top());
        System.out.println("Minimum after pop: " + obj.getMin());

        obj.push(1);

        System.out.println("New minimum: " + obj.getMin());
    }
}
