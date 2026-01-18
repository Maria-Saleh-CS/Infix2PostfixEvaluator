// Queue implementation using a singly linked list
class Queue<T> {
    private Node<T> front, rear; // Front and rear pointers for the queue

    // Constructor to initialize an empty queue
    public Queue() {
        front = rear = null;
    }

    // Check if the queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Add an element to the rear of the queue
    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode; // Link new node at the rear
        rear = newNode;      // Update rear to the new node
    }

    // Remove an element from the front of the queue
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue Underflow");
        }
        T data = front.data;
        front = front.next; // Move front to the next node
        if (front == null) { // If queue becomes empty
            rear = null;
        }
        return data;
    }

    // Convert queue contents to a string
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> current = front;
        while (current != null) {
            sb.append(current.data).append(" ");
            current = current.next;
        }
        return sb.toString().trim();
    }
}
