// Stack implementation using a singly linked list
class Stack<T> {
    private Node<T> top; // Pointer to the top of the stack

    // Constructor to initialize an empty stack
    public Stack() {
        top = null; // Stack is empty initially
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Add an element to the stack
    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top; // Link the new node to the current top of the stack
        top = newNode;      // Update the top pointer to the new node
    }

    // Remove and return the top element of the stack
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack Underflow");
        }
        T data = top.data;
        top = top.next; // Update the top pointer to the next node
        return data;
    }

    // Return the top element of the stack without removing it
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return top.data;
    }
}
