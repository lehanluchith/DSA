package datastructures.linkedlists.singly;

//manages entire chain of nodes
public class SinglyLinkedList {
	
	private ListNode head;  //starting point of the list
	
	//represents a single element in the chain
	private static class ListNode {
		private int data;  //actual value stored in node
		private ListNode next;  //link to the next node
		
		//constructor
		public ListNode(int data) {
			this.data = data;
			this.next = null;  //by default, a new node does not link to anything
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
	
	//length method
	public int length() {
		if (head == null) {
			return 0;
		}
		int count = 0;
		ListNode current = head;
		
		while (current != null) {
			count++;
			current = current.next;
		}
		return count;
	}
	
	//insertFirst method
	public void insertFirst(int value) {
		ListNode newNode = new ListNode(value);
		
		newNode.next = head;
		head = newNode;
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
	
	//insert method (given position)
	public void insert(int value, int position) {
		ListNode node = new ListNode(value);
		
		if(position == 1) {
			node.next = head;
			head = node;
			
		} else {
			ListNode previous = head;
			int point = 1;  //to find the position - 1
			
			while(point < position - 1) {
				previous = previous.next;
				point++;
			}
			ListNode current = previous.next;  //temporarily assign value of position + 1
			previous.next = node;
			node.next = current;
		}
	}
	
	//deleteFirst method
	public ListNode deleteFirst() {
		if (head == null) {
			return null;
		}
		ListNode temp = head;
		
		head = head.next;
		temp.next = null;
		return temp;
	}
	
	//deleteLast method
	public ListNode deleteLast() {
		if(head == null || head.next == null) {
			return head;
		}
		ListNode current = head;
		ListNode previous = null;
		
		while (current.next != null) {
			previous = current;
			current = current.next;
		}
		previous.next = null;
		return current;
	}
	
	//delete method (given position)
	public void delete(int position) {
		if (position == 1) {
			head = head.next;
			
		} else {
			ListNode previous = head;
			int point = 1;  //to find position - 1
			
			while (point < position - 1) {
				previous = previous.next;
				point++;
			}
			ListNode current = previous.next;
			previous.next = current.next;
		}
	}
	
	
	public static void main(String[] args) {
		SinglyLinkedList sll = new SinglyLinkedList();
		
		//manually assign nodes
		ListNode first = new ListNode(10);
		ListNode second = new ListNode(1);
		ListNode third = new ListNode(8);
		ListNode fourth = new ListNode(11);
		
		//connect nodes together to form a chain
		first.next = second;  //10 --> 1
		second.next = third;  //1 --> 8
		third.next = fourth;  //8 --> 11 --> null
		
		//assign the start of the list to the instance variable
		sll.head = first;
		
		sll.display();
		
		System.out.println("Length of singly linked list: " + sll.length());
		
		sll.insertFirst(15);
		sll.insertFirst(33);
		sll.display();
		
		sll.insertLast(5);
		sll.insertLast(100);
		sll.display();
		
		sll.insert(9, 5);  //value: 9, position: 5
		sll.display();
		sll.insert(20, 1);  //value: 20, position: 1
		sll.display();
		
		System.out.println(sll.deleteFirst().data);
		sll.display();
		
		System.out.println(sll.deleteLast().data);
		sll.display();
		
		sll.delete(8);  //value: 100
		sll.display();
		sll.delete(5);  //value: 9
		sll.display();
	}
}
