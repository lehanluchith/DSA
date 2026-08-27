package datastructures.linkedlists.singly;

public class MiddleNode {
	private ListNode head;
	
	private static class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	//getMiddleNode method
	public ListNode getMiddleNode() {
		if (head == null) {
			return null;
		}
		ListNode slow = head;
		ListNode fast = head;
		
		while (fast != null && fast.next != null) {
			slow = slow.next;  //one step
			fast = slow.next.next;  //two steps
		}
		return slow;   //slow is pointed to the middle node
	}
	
	public static void main(String[] args) {
		MiddleNode sll = new MiddleNode();
		
		ListNode first = new ListNode(11);
		ListNode second = new ListNode(1);
		ListNode third = new ListNode(8);
		ListNode fourth = new ListNode(10);
		ListNode fifth = new ListNode(15);
		
		first.next = second;
		second.next = third;
		third.next = fourth;
		fourth.next = fifth;
		
		sll.head = first;
		
		ListNode middle = sll.getMiddleNode();
		
		System.out.println("The Middle node: " + middle.data);
	}
}
