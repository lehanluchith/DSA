package datastructures.queues;

import java.util.NoSuchElementException;

public class BinaryNumbersQueue {
	private ListNode front;
	private ListNode rear;
	private int length;
	
	public BinaryNumbersQueue() {
		this.front = null;
		this.rear = null;
		this.length = 0;
	}
	
	private class ListNode {
		private String data;
		private ListNode next;
		
		public ListNode(String data) {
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
	
	public void enqueue(String data) {
		ListNode newData = new ListNode(data);
		
		if (isEmpty()) {
			front = newData;
			
		} else {
			rear.next = newData;
		}
		rear = newData;
		length++;
	}
	
	public String dequeue() {
		if (isEmpty()) {
			throw new NoSuchElementException("Queue is already empty.");
		}
		String result = front.data;
		front = front.next;
		
		if (front == null) {
			rear = null;
		}
		length--;
		return result;
	}
	
	//method to generate binary numbers from 1 to n
	public static String[] generateBinaryNumbers(int n) {
		if (n <= 0) {
			return new String[0];
		}
		
		String[] result = new String[n];
		BinaryNumbersQueue queue = new BinaryNumbersQueue();
		
		//enqueue first binary number
		queue.enqueue("1");
		
		for (int i = 0; i < n; i++) {
			result[i] = queue.dequeue();  //dequeue front element and store in result array
			
			//generate next binary numbers by appending "0" and "1"
			queue.enqueue(result[i] + "0");
			queue.enqueue(result[i] + "1");
		}
		return result;
	}
	
	public static void main(String[] args) {
		String[] binaryNumbers = generateBinaryNumbers(10);
		
		for (int i = 0; i < binaryNumbers.length; i++) {
			System.out.println("Decimal " + (i + 1) + " = Binary " + binaryNumbers[i]);
		}
	}
}
