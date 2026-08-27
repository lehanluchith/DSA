package datastructures.linkedlists.singly;

public class FloydCycleDetectionAlgorithm {
	private ListNode head;
	
	private class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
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
	
	//startingNode method
	public ListNode startingNode() {
		ListNode fast = head;
		ListNode slow = head;
		
		while (fast != null && fast.next != null) {
			fast = fast.next.next;
			slow = slow.next;
			
			if (fast == slow) {
				return getStartingNode(slow);
			}
		}
		return null;
	}
	
	//getStartingNode method
	public ListNode getStartingNode (ListNode slow) {
		ListNode temp = head;
		
		while (temp != slow) {
			temp = temp.next;
			slow = slow.next;
		}
		return temp;  //starting node of the loop
	}
	
	public static void main(String[] args) {
		FloydCycleDetectionAlgorithm sll = new FloydCycleDetectionAlgorithm();
		
		sll.createLoopLinkedList();
		
		ListNode start = sll.startingNode();
		
		System.out.println("Starting point of the linked list: " + start.data);
	}
}
