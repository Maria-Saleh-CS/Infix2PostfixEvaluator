// Node class for linked list (user-defined)
class Node<T> {
    T data;         // Data stored in the node
    Node<T> next;   // Reference to the next node

    // Constructor to initialize a node with data
    Node(T data) {
        this.data = data;
        this.next = null;
    }
}
