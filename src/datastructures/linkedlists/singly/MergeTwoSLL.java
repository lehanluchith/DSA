package datastructures.linkedlists.singly;

public class MergeTwoSLL {
	private ListNode head;
	
	private static class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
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
	
	//display method
	public void display() {
		ListNode current = head;
		
		while (current != null) {
			System.out.print(current.data + " --> ");
			current = current.next;
		}
		System.out.println("null");
	}
	
	//merge method
	public static ListNode merge(ListNode a, ListNode b) {
		ListNode temp = new ListNode(0);
		ListNode tail = temp;
		
		while (a != null && b != null) {
			//compare the data of both heads and connect the smaller node
			if (a.data <= b.data) {
				tail.next = a;
				a = a.next;
				
			} else {
				tail.next = b;
				b = b.next;
			}
			tail = tail.next;
		}
		
		//if one list becomes empty
		if (a == null) {
			tail.next = b;
			
		} else {
			tail.next = a;
		}
		return temp.next;  //actual start of the merged list
	}
	
	public static void main(String[] args) {
		MergeTwoSLL sll1 = new MergeTwoSLL();
		sll1.insertLast(1);
		sll1.insertLast(4);
		sll1.insertLast(8);
		
		MergeTwoSLL sll2 = new MergeTwoSLL();
		sll2.insertLast(3);
		sll2.insertLast(5);
		sll2.insertLast(8);
		sll2.insertLast(9);
		sll2.insertLast(14);
		
		sll1.display();
		sll2.display();
		
		MergeTwoSLL resultSLL = new MergeTwoSLL();
		resultSLL.head = merge(sll1.head, sll2.head);
		
		resultSLL.display();
	}
}
