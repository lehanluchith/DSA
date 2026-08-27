package datastructures.linkedlists.doubly;

import java.util.NoSuchElementException;

public class DoublyLinkedList {
	
	private ListNode head;
	private ListNode tail;
	private int length;
	
	//represents a single node with two structural links
	private static class ListNode {
		private int data;
		private ListNode next;
		private ListNode previous;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
			this.previous = null;
			
		}
	}
	
	public DoublyLinkedList() {
		this.head = null;
		this.tail = null;
		this.length = 0;
	}
	
	//isEmpty method
	public boolean isEmpty() {
		return length == 0;  //head == null
	}
	
	//getLength method
	public int getLength() {
		return length;
	}
	
	//displayForward method
	public void displayForward() {
		if (head == null) {
			return;
		}
		ListNode temp = head;
		
		while (temp != null) {
			System.out.print(temp.data + " --> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	//displayBackward method
	public void displayBackward() {
		if (tail == null) {
			return;
		}
		ListNode temp = tail;
		while (temp != null) {
			System.out.print(temp.data + " --> ");
			temp = temp.previous;
		}
		System.out.println("null");
	}
	
	//insertFirst method
	public void insertFirst(int value) {
		ListNode newNode = new ListNode(value);
		
		if (isEmpty()) {
			tail = newNode;
		} else {
			head.previous = newNode;
		}
		newNode.next = head;
		head = newNode;
		length++;
	}
	
	//insertLast method
	public void insertLast(int value) {
		ListNode newNode = new ListNode(value);
		
		if (isEmpty()) {
			head = newNode;
			
		} else {
			tail.next = newNode;
			newNode.previous = tail;
		}
		tail = newNode;
		length++;
	}
	
	//deleteFirst method
	public ListNode deleteFirst() {
		if (isEmpty()) {
			throw new NoSuchElementException();
		}
		ListNode temp = head;
		
		if (head == tail) {
			tail = null;
			
		} else {
			//break the backward link from the second node to the head
			head.next.previous = null;
		}
		head = head.next;
		temp.next = null;
		length--;
		return temp;
	}
	
	//deleteLast method
	public ListNode deleteLast() {
		if (isEmpty()) {
			throw new NoSuchElementException();
		}
		ListNode temp = tail;
		
		if (head == tail) {
			head = null;
			
		} else {
			//break the forward link from the second-to-last node to the head
			tail.previous.next = null;
		}
		tail = tail.previous;
		temp.previous = null;
		length--;
		return temp;
	}
	
	public static void main(String[] args) {
		DoublyLinkedList dll = new DoublyLinkedList();
		
		//manually assign nodes
		ListNode first = new ListNode(1);
		ListNode second = new ListNode(10);
		ListNode third = new ListNode(15);
		
		//assign the head and tail tracking pointers
		dll.head = first;
		dll.tail = third;
		dll.length = 3;
		
		//connect the nodes together in both direction
		first.next = second;
		second.previous = first;
		second.next = third;
		third.previous = second;
		
		dll.displayForward();
		dll.displayBackward();
		
		dll.insertFirst(2);
		dll.displayForward();
		dll.displayBackward();
		
		dll.insertFirst(7);
		dll.displayForward();
		dll.displayBackward();
		
		dll.deleteFirst();
		dll.displayForward();
		dll.displayBackward();
		
		dll.deleteLast();
		dll.displayForward();
		dll.displayBackward();
	}
}
