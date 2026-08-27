package datastructures.stacks;

import java.util.EmptyStackException;

public class LinkedListStack {
	private ListNode top;
	private int size;
	
	private class ListNode {
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	
	public LinkedListStack() {
		top = null;
		size = 0;
	}
	
	public int size() {
		return size;
	}
	
	public boolean isEmpty() {
		return size == 0;
	}
	
	//push method
	public void push(int data) {
		ListNode newData = new ListNode(data);
		
		newData.next = top;
		top = newData;
		size++;
	}
	
	//pop method
	public int pop() {
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		int temp = top.data;
		top = top.next;
		size--;
		return temp;
	}
	
	//peek method
	public int peek() {
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		return top.data;
	}
	
	public static void main(String[] args) {
		LinkedListStack stack = new LinkedListStack();
		
		stack.push(10);
		stack.push(15);
		stack.push(20);
		System.out.println(stack.peek());
		
		stack.pop();
		System.out.println(stack.peek());
	}
}
