package datastructures.linkedlists.singly;

public class NthNodeFromEnd {
	private ListNode head;
	
	private static class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	//getNthNodeFromEnd method
	public ListNode getNthNodeFromEnd(int n) {
		if (head == null) {
			return null;
		}
		if (n <= 0) {
			throw new IllegalArgumentException("Invalid value: n = " + n);
		}
		ListNode master = head;
		ListNode reference = head;
		int count = 0;
		
		//create a gap of size 'n'
		while (count < n) {
			if (reference == null) {
				throw new IllegalArgumentException(n + " is greater than the number of nodes in the list.");
			}
			reference = reference.next;
			count++;
		}
		while (reference != null) {
			reference = reference.next;
			master = master.next;
		}
		return master;  //master is pointed to the N-th node from end
	}
	
	public static void main(String[] args) {
		NthNodeFromEnd sll = new NthNodeFromEnd();
		
		ListNode first = new ListNode(15);
		ListNode second = new ListNode(11);
		ListNode third = new ListNode(1);
		ListNode fourth = new ListNode(8);
		ListNode fifth = new ListNode(10);
		
		first.next = second;
		second.next = third;
		third.next = fourth;
		fourth.next = fifth;
		
		sll.head = first;
		
		ListNode nthNode = sll.getNthNodeFromEnd(3);
		
		System.out.println("N-th node from end: " + nthNode.data);
	}
}
