import java.util.Stack;

class MyQueue {

    Stack<Integer> inputStack = new Stack<>();
    Stack<Integer> outputStack = new Stack<>();

    // Push element into queue
    public void push(int x) {
        inputStack.push(x);
    }

    // Remove and return front element
    public int pop() {

        if (outputStack.isEmpty()) {

            while (!inputStack.isEmpty()) {
                outputStack.push(inputStack.pop());
            }
        }

        return outputStack.pop();
    }

    // Return front element
    public int peek() {

        if (outputStack.isEmpty()) {

            while (!inputStack.isEmpty()) {
                outputStack.push(inputStack.pop());
            }
        }

        return outputStack.peek();
    }

    // Check if queue is empty
    public boolean empty() {
        return inputStack.isEmpty() && outputStack.isEmpty();
    }
}

public class LeetCode232 {

    public static void main(String[] args) {

        MyQueue queue = new MyQueue();

        // Insert elements
        queue.push(10);
        queue.push(20);
        queue.push(30);

        // Display front element
        System.out.println("Front: " + queue.peek());

        // Remove element
        System.out.println("Removed: " + queue.pop());

        // Display front after removal
        System.out.println("Front: " + queue.peek());

        // Insert another element
        queue.push(40);

        System.out.println("Removed: " + queue.pop());
        System.out.println("Removed: " + queue.pop());
        System.out.println("Removed: " + queue.pop());

        // Check queue
        System.out.println("Is queue empty? " + queue.empty());
    }
}