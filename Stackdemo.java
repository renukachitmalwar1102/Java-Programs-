
   
import java.util.Scanner;

// Custom Exception: Stack Full
class StackFullException extends Exception {
    public StackFullException(String msg) {
        super(msg);
    }
}

// Custom Exception: Stack Empty
class StackEmptyException extends Exception {
    public StackEmptyException(String msg) {
        super(msg);
    }
}

// Stack Interface
interface Stack {
    void push(int x) throws StackFullException;
    int pop() throws StackEmptyException;
    int peak() throws StackEmptyException;
    boolean isFull();
    boolean isEmpty();
}

// Stack Implementation
class MyStack implements Stack {
    private int top;
    private int[] a;

    public MyStack() {
        top = -1;
        a = new int[5];
    }

    public MyStack(int n) {
        top = -1;
        a = new int[n];
    }

    @Override
    public void push(int x) throws StackFullException {
        if (isFull()) {
            throw new StackFullException("Stack is full. Cannot push: " + x);
        }
        a[++top] = x;
        System.out.println(x + " pushed to stack.");
    }

    @Override
    public int pop() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("Stack is empty. Cannot pop.");
        }
        return a[top--];
    }

    @Override
    public int peak() throws StackEmptyException {
        if (isEmpty()) {
            throw new StackEmptyException("Stack is empty. Cannot peek.");
        }
        return a[top];
    }

    @Override
    public boolean isEmpty() {
        return (top == -1);
    }

    @Override
    public boolean isFull() {
        return (top == a.length - 1);
    }

    public void display() throws StackEmptyException, StackFullException {
        if (isEmpty()) {
            throw new StackEmptyException("Cannot display. Stack is empty.");
        }
        if (isFull()) {
            throw new StackFullException("Stack is full. Displaying elements:");
        }

        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(a[i]);
        }
    }
} //  end of MyStack

// Main Class
public class StackDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        MyStack stack = new MyStack(size);
        int choice;

        do {
            System.out.println("\n--- Stack Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to push: ");
                    int element = sc.nextInt();
                    try {
                        stack.push(element);
                    } catch (StackFullException e) {
                        System.out.println("Exception: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        int popped = stack.pop();
                        System.out.println("Popped element: " + popped);
                    } catch (StackEmptyException e) {
                        System.out.println("Exception: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        int top = stack.peak();
                        System.out.println("Top element: " + top);
                    } catch (StackEmptyException e) {
                        System.out.println("Exception: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        stack.display();
                    } catch (StackEmptyException | StackFullException e) {
                        System.out.println("Exception: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
