package linklist;

public class LinkedList {

    static Node head;

    public LinkedList() {
        this.head = null;
    }

    // Find a value in the linked list
    public boolean findValue(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                return true; // Value found
            }
            current = current.next;
        }
        return false; // Value not found
    }

    // Insert a new node at any position in the linked list
    public void insertAtPosition(int value, int position) {
        Node newNode = new Node(value);

        if (position == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        for (int i = 0; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position. Node not inserted.");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    // Delete a node with a specific value from the linked list
    public void deleteValue(int value) {
        Node current = head;
        Node previous = null;

        // If the value is in the first node
        if (current != null && current.data == value) {
            head = current.next;
            return;
        }

        // Search for the value to delete
        while (current != null && current.data != value) {
            previous = current;
            current = current.next;
        }

        // If the value is not present
        if (current == null) {
            System.out.println("Value not found. Node not deleted.");
            return;
        }

        // Unlink the node from the linked list
        previous.next = current.next;
    }

    // Display the linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();

        // Inserting nodes at the end
        linkedList.insertAtPosition(1, 0);
        linkedList.insertAtPosition(2, 1);
        linkedList.insertAtPosition(3, 2);

        // Displaying the linked list
        System.out.println("Linked List: ");
        linkedList.display();

        // Finding a value
        int searchValue = 2;
        System.out.println("Is " + searchValue + " present? " + linkedList.findValue(searchValue));

        // Inserting a new node at a specific position
        linkedList.insertAtPosition(4, 1);

        // Displaying the updated linked list
        System.out.println("Linked List after insertion: ");
        linkedList.display();

        // Deleting a node with a specific value
        int deleteValue = 2;
        linkedList.deleteValue(deleteValue);

        // Displaying the linked list after deletion
        System.out.println("Linked List after deletion of " + deleteValue + ": ");
        linkedList.display();
    }
}
