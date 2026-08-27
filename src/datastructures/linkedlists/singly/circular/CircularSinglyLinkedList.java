package datastructures.linkedlists.singly.circular;

import java.util.NoSuchElementException;

public class CircularSinglyLinkedList {
	private ListNode last;
	private int length;
	
	private static class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
			
		}
	}
	
	public CircularSinglyLinkedList() {
		this.last = null;
		this.length = 0;
	}
	
	//getLength method
	public int getLength() {
		return length;
	}
	
	//isEmpty method
	public boolean isEmpty() {
		return length == 0;  //last == null
	}
	
	//display method
	public void display() {
		if (last == null) {
			System.out.println("null");
			return;
		}
		ListNode first = last.next;  //start from the head
		ListNode current = first;
		
		while (first != last) {
			System.out.print(current.data + " --> ");
			current = current.next;
			
			if (current == first) {
				break;  //break the loop once wrap back to the start
			}
		}
		System.out.println("(circles back to " + first.data + ")");
	}
	
	//insertFirst method
	public void insertFirst(int data) {
		ListNode newNode = new ListNode(data);
		
		if (last == null) {
			last = newNode;
			last.next = last;  //points to itself
			
		} else {
			newNode.next = last.next;
			last.next = newNode;
		}
		length++;
	}
	
	//insertLast method
	public void insertLast(int data) {
		ListNode newNode = new ListNode(data);
		
		if (last == null) {
			last = newNode;
			last.next = last;  //points to itself
			
		} else {
			newNode.next = last.next;
			last.next = newNode;
			last = newNode;
		}
		length++;
	}
	
	//deleteFirst method
	public ListNode deleteFirst() {
		if (isEmpty()) {
			throw new NoSuchElementException("List is already empty");
		}
		ListNode temp = last.next;
		
		if (last.next == last) {
			last = null;  //if only one node in the list
		} else {
			last.next = temp.next;
		}
		temp.next = null;  //break the link from the deleted node
		length--;
		return temp;
	}
	
	public static void main(String[] args) {
		CircularSinglyLinkedList csll = new CircularSinglyLinkedList();
		
		//manually assign nodes
		ListNode first = new ListNode(5);
		ListNode second = new ListNode(10);
		ListNode third = new ListNode(15);
		ListNode fourth = new ListNode(20);
		
		//connect nodes together and make the list circular
		first.next = second;
		second.next = third;
		third.next = fourth;
		fourth.next = first;
		
		//assign the tracking pointer
		csll.last = fourth;
		csll.length = 4;
		
		csll.display();
		
		csll.insertFirst(11);
		csll.display();
		
		csll.insertLast(1);
		csll.display();
		
		csll.deleteFirst();
		csll.display();
	}
}
