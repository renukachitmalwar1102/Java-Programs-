import java.util.Scanner;

class QueueFullException extends Exception {
    public QueueFullException(String m) {
        super(m);
    }
}

class QueueEmptyException extends Exception {
    public QueueEmptyException(String m) {
        super(m);
    }
}


interface Queue {
    public void enqueue(int x) throws QueueFullException;
    public int dequeue() throws QueueEmptyException;
    public int peek() throws QueueEmptyException;
    public boolean isFull();
    public boolean isEmpty();
}


public class myqueue implements Queue {
    private int front;
    private int rear;
    private int[] q;

    public myqueue(int n) {
        q = new int[n];
        front = 0;
        rear = -1;
    }

    
    public void enqueue(int x) throws QueueFullException {
        if (isFull()) throw new QueueFullException("Queue is already full");
        q[++rear] = x;
    }

    
    public int dequeue() throws QueueEmptyException {
        if (isEmpty()) throw new QueueEmptyException("Queue is empty");
        int value = q[front++];
        return value;
    }

    
    public int peek() throws QueueEmptyException {
        if (isEmpty()) throw new QueueEmptyException("Queue is empty");
        return q[front];
    }

    
    public boolean isFull() {
        return (rear == q.length - 1);
    }

    
    public boolean isEmpty() {
        return (front > rear); //0> -1
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(q[i] + " ");
            }
            System.out.println();
        }
    }

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of queue: ");
        int n = sc.nextInt();

        myqueue qu = new myqueue(n);

        while (true) {
            System.out.println("\n Queue Menu ");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter element to enqueue: ");
                        int val = sc.nextInt();
                        qu.enqueue(val);
                        break;
                    case 2:
                        System.out.println("Dequeued element: " + qu.dequeue());
                        break;
                    case 3:
                        System.out.println("Front element: " + qu.peek());
                        break;
                    case 4:
                        qu.display();
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (QueueFullException | QueueEmptyException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}