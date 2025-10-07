package linklist;

public class Main {

	public static void main(String[] args) {
		DoublyLiskedList D = new DoublyLiskedList();
		
		D.insertAtBeginning(4);
		D.insertAtBeginning(44);
		D.insertAtBeginning(54);
		
		System.out.println("Display Forward :");
		D.displayForward();
		
		
		System.out.println("Display Backwad:  ");
		D.displayBackward();
		
		D.delete(44);
		
		System.out.println("Douly linkedList Forward after Deletion");
		D.displayForward();
	}

}
