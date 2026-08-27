package datastructures.linkedlists.singly;

public class SearchElement {
	private ListNode head;
	
	//represent a single node in linked list
	private static class ListNode {
		private int data;
		private ListNode next;
		
		//constructor
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	//find method
	public boolean find(ListNode head, int searchKey) {
		if (head == null) {
			return false;
		}
		ListNode current = head;
		
		while (current != null) {
			if (current.data == searchKey) {
				return true;
			}
			current = current.next;
		}
		return false;
	}
	
	public static void main(String[] args) {
		SearchElement sll = new SearchElement();
		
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
		
		if (sll.find(sll.head, 12)) {
			System.out.println("Search key found!");
		} else {
			System.out.println("Search key not found!");
		}
	}
}
