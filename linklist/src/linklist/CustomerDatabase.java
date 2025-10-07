package linklist;

public class CustomerDatabase {
	private Node head;
	
public void addCus(String Name, int ID) {
	Node newNode = new Node(Name, ID);
	if(head == null) {
		head = newNode;
	}else {
		Node current = head;
		while(current.next != null) {
			current = current.next;
		}
		current.next = newNode;
	}
	System.out.println("Customer added:" +Name);
}
public void deleteID(int ID) {
	if(head == null) {
		System.out.println("Database is empty:");
		return;
		
	}if(head.ID == ID){
		head =head.next;
		System.out.println("Customer ID deleted:"+ID);
		return;
	}
		Node current = head;
		while(current.next != null && current.next.ID != ID) {
			current = current.next;
			
		}if(current.next == null) {
			System.out.println("Customer not found with ID: " +ID);
		
		
	}else {
		current.next = current.next.next;
		System.out.println("Customer deleted with ID: " + ID);
	}
}
public void searchCustomer(int ID) {
	Node current = head;
	while (current != null) {
		if(current.ID == ID) {
			System.out.println("Coustomer Found: "+ current.Name + ", ID :" + ID);
			return;
		}
		current = current.next;
	}
	System.out.println("Cusotmer not Found with ID" +ID);
}

public void DisplayCus() {
	Node current = head;
	if(head == null) {
		System.out.println("DataBase is empty:");
		return;
	}
	System.out.println("DataBase of Customer: ");
	while(current != null) {
		System.out.println("Name: "+current.Name+", ID:" +current.ID);
		current = current.next;
	}


}
public void main(String args[]) {

	CustomerDatabase cs = new CustomerDatabase();
	cs.addCus("muhammmad", 44330);
	cs.addCus("muhammmad", 44330);	
	cs.addCus("muhammmad", 44330);
	cs.DisplayCus();
	cs.deleteID(44330);
	cs.DisplayCus();


   }
 }
