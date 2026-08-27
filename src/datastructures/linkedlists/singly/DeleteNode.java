package datastructures.linkedlists.singly;

public class DeleteNode {
	private ListNode head;
	
	private class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	//display method
	public void display() {
		ListNode current = head;
		
		while (current != null) {
			System.out.print(current.data + " --> ");
			current = current.next;
		}
		System.out.println("null");
	}
	
	//insertLast method
	public void insertLast(int value) {
		ListNode newNode = new ListNode(value);
		
		if (head == null) {
			head = newNode;
			return;
		}
		ListNode current = head;
		
		while (current.next != null) {
			current = current.next;
		}
		current.next = newNode;
	}
	
	//deleteNode method (key)
	public void deleteNode(int key) {
		ListNode current = head;
		ListNode temp = null;
		
		if (current != null && current.data == key) {
			head = current.next;
			return;
		}
		while (current != null && current.data != key) {
			temp = current;
			current = current.next;
		}
		if (current == null) {
			return;  //nothing to delete
		}
		//unlink the node from the linked list
		temp.next = current.next;
	}
	
	public static void main(String[] args) {
		DeleteNode sll = new DeleteNode();
		
		sll.insertLast(1);
		sll.insertLast(8);
		sll.insertLast(10);
		sll.insertLast(11);
		sll.insertLast(16);
		
		sll.display();
		
		sll.deleteNode(11);
		
		sll.display();
	}
}
