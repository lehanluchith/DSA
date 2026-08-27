package datastructures.linkedlists.singly;

public class InsertNodeSortedSLL {
	private ListNode head;
	
	private static class ListNode {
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
	
	//insertInSortedList method
	public ListNode insertInSortedList(int value) {
		ListNode newNode = new ListNode(value);
		
		if (head == null) {
			head = newNode;
			return head;
		}
		ListNode current = head;
		ListNode temp = null;
		
		while (current != null && current.data < newNode.data) {
			temp = current;  //keep a reference to the current node
			current = current.next;
		}
		newNode.next = current;
		temp.next = newNode;
		return head;
	}
	
	public static void main(String[] args) {
		InsertNodeSortedSLL sll = new InsertNodeSortedSLL();
		
		sll.insertLast(1);
		sll.insertLast(8);
		sll.insertLast(10);
		sll.insertLast(16);
		
		sll.display();
		
		sll.insertInSortedList(14);
		sll.insertInSortedList(11);
		
		sll.display();
	}
}
