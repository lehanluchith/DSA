package datastructures.linkedlists.singly;

public class ReversedSLL {
	private ListNode head;
	
	private static class ListNode {
		private int data;
		private ListNode next;
		
		//constructor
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
	
	//reverse method
	public ListNode reverse(ListNode head) {
		if (head == null) {
			return head;
		}
		ListNode current = head;
		ListNode previous = null;
		ListNode following = null;
		
		while (current != null) {
			following = current.next;
			current.next = previous;  //break the pointer
			previous = current;
			current = following;
		}
		return previous;  //previous becomes the new head
	}
	
	public static void main(String[] args) {
		ReversedSLL sll = new ReversedSLL();
		
		//assign nodes
		ListNode first = new ListNode(10);
		ListNode second = new ListNode(8);
		ListNode third = new ListNode(1);
		ListNode fourth = new ListNode(11);
		
		//connect nodes together
		first.next = second;
		second.next = third;
		third.next = fourth;
		
		//assign the start of the list to the instance variable
		sll.head = first;
		
		sll.display();
		
		//reverse the list and update the head reference
		sll.head = sll.reverse(sll.head);
		sll.display();
	}
}
