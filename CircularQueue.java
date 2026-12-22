package assigment;
import java.util.Scanner;

public class CircularQueue {

    int[] queue;
    int front, rear, size, capacity;

    // Constructor
    CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];

        front = -1;
        rear = -1;
        size = 0;
    }

    // Check Empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check Full
    public boolean isFull() {
        return size == capacity;
    }

    // Insert Element
    public void enqueue(int value) {

        if (isFull()) {
            System.out.println("Queue is Full!");
            return;
        }

        // Check duplicate
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;

            if (queue[index] == value) {
                System.out.println("Duplicate value is not allowed!");
                return;
            }
        }

        if (isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;

        System.out.println("Element inserted successfully.");
    }

    // Search Element
    public boolean search(int value) {

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            if (queue[index] == value) {
                return true;
            }
        }

        return false;
    }

    // Remove Specific Element
    public void dequeue(int value) {

        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        if (!search(value)) {
            System.out.println("Element not found!");
            return;
        }

        int[] temp = new int[capacity];
        int count = 0;

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            if (queue[index] != value) {
                temp[count] = queue[index];
                count++;
            }
        }

        // Update queue
        for (int i = 0; i < count; i++) {
            queue[i] = temp[i];
        }

        size = count;

        if (size == 0) {
            front = -1;
            rear = -1;
        } else {
            front = 0;
            rear = size - 1;
        }

        System.out.println(value + " removed successfully.");
    }

    // Display Queue
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        System.out.print("Queue elements: ");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    // Main Method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter queue capacity: ");
        int capacity = input.nextInt();

        if (capacity <= 0) {
            System.out.println("Capacity must be greater than zero!");
            input.close();
            return;
        }

        CircularQueue q = new CircularQueue(capacity);

        int choice;

        do {

            System.out.println("\n===== CIRCULAR QUEUE =====");
            System.out.println("1. Insert Element");
            System.out.println("2. Remove Element");
            System.out.println("3. Display Queue");
            System.out.println("4. Search Element");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element: ");
                    int value = input.nextInt();
                    q.enqueue(value);
                    break;

                case 2:
                    System.out.print("Enter element to remove: ");
                    int remove = input.nextInt();
                    q.dequeue(remove);
                    break;

                case 3:
                    q.display();
                    break;

                case 4:
                    System.out.print("Enter element to search: ");
                    int search = input.nextInt();

                    if (q.search(search)) {
                        System.out.println("Element found!");
                    } else {
                        System.out.println("Element not found!");
                    }
                    break;

                case 5:
                    System.out.println("Program closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        input.close();
    }
}