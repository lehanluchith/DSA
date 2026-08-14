package linkedlists.singly;

public class DetectLoop {
	private ListNode head;
	
	private static class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	//findLoop method
	public boolean findLoop() {
		ListNode fast  = head;
		ListNode slow = head;
		
		while (fast != null && fast.next != null) {
			fast = fast.next.next;
			slow = slow.next;
			
			if (slow == fast) {
				return true;
			}
		}
		return false;
	}
	
	//createLoopLinkedList method
	public void createLoopLinkedList() {
		ListNode first = new ListNode(1);
		ListNode second = new ListNode(2);
		ListNode third = new ListNode(3);
		ListNode fourth = new ListNode(4);
		ListNode fifth = new ListNode(5);
		ListNode sixth = new ListNode(6);
		
		head = first;
		first.next = second;
		second.next = third;
		third.next = fourth;
		fourth.next = fifth;
		fifth.next = sixth;
		sixth.next = third;
	}
	
	public static void main(String[] args) {
		DetectLoop sll = new DetectLoop();
		
		sll.createLoopLinkedList();
		
		System.out.println(sll.findLoop());
	}
}
