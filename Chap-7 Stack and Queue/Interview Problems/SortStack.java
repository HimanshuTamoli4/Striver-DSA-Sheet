public class 14Sort_Stack {
    
}

import java.util.Stack;

public class SortStack {

    public static void sortedInsert(Stack<Integer> stack, int num) {
        // base case
        if (stack.isEmpty() || (!stack.isEmpty() && stack.peek() < num)) {
            stack.push(num);
            return;
        }

        int n = stack.pop();

        // recursive call
        sortedInsert(stack, num);

        stack.push(n);
    }

    public static void sortStack(Stack<Integer> stack) {
        // base case
        if (stack.isEmpty()) {
            return;
        }

        int num = stack.pop();

        // recursive call
        sortStack(stack);

        sortedInsert(stack, num);
    }

    // For testing
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);

        sortStack(stack);

        System.out.println("Sorted Stack (top to bottom):");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}
