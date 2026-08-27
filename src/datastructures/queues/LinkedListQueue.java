package datastructures.queues;

import java.util.NoSuchElementException;

public class LinkedListQueue {
	private ListNode front;
	private ListNode rear;
	private int length;
	
	public LinkedListQueue() {
		this.front = null;
		this.rear = null;
		this.length = 0;
	}
	
	private class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	public int length() {
		return length;
	}
	
	public boolean isEmpty() {
		return length == 0;
	}
	
	//display method
	public void display() {
		if (isEmpty()) {
			return;
		}
		
		ListNode current = front;
		
		while (current != null) {
			System.out.print(current.data + " --> ");
			current = current.next;
		}
		System.out.println("null");
	}
	
	//enqueue method (insert)
	public void enqueue(int data) {
		ListNode newData = new ListNode(data);
		
		if (isEmpty()) {
			front = newData;
			
		} else {
			rear.next = newData;
		}
		rear = newData;
		length++;
	}
	
	//dequeue method (delete)
	public int dequeue() {
		if (isEmpty()) {
			throw new NoSuchElementException("Queue is already empty.");
		}
		int result = front.data;
		front = front.next;
		
		if (front == null) {
			rear = null;
		}
		length--;
		return result;
	}
	
	//getFirst method
	public int getFirst() {
		if (isEmpty()) {
			throw new NoSuchElementException("Queue is already empty.");
		}
		return front.data;
	}
	
	//getLast method
	public int getLast() {
		if (isEmpty()) {
			throw new NoSuchElementException("Queue is already empty.");
		}
		return rear.data;
	}
	
	public static void main(String[] args) {
		LinkedListQueue myQueue = new LinkedListQueue();
		
		myQueue.enqueue(10);
		myQueue.enqueue(15);
		myQueue.enqueue(20);
		myQueue.enqueue(25);
		myQueue.display();
		
		myQueue.dequeue();
		myQueue.display();
		
		myQueue.dequeue();
		myQueue.display();
		
		System.out.println(myQueue.getFirst());
		System.out.println(myQueue.getLast());
	}
}
