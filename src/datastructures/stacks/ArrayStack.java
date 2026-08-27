package datastructures.stacks;

import java.util.EmptyStackException;

public class ArrayStack {
	private int top;
	private int[] arr;
	private int capacity;
	
	public ArrayStack(int capacity) {
		this.capacity = capacity;
		this.arr = new int[capacity];
		this.top = -1;
	}
	
	//default constructor with a standard size 10
	public ArrayStack() {
		this(10);
	}
	
	public boolean isEmpty() {
		return top == -1;
	}
	
	public boolean isFull() {
		return top == capacity - 1;
	}
	
	public int size() {
		return top + 1;
	}
	
	//push method
	public void push(int data) {
		if (isFull()) {
			throw new RuntimeException("Stack is full!");
		}
		top++;
		arr[top] = data;
	}
	
	//pop method
	public int pop() {
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		int result = arr[top];
		top--;
		return result;
	}
	
	//peek method
	public int peek() {
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		return arr[top];
	}
	
	public static void main(String[] args) {
		ArrayStack stack = new ArrayStack(5);
		
		stack.push(8);
		stack.push(4);
		stack.push(3);
		
		System.out.println(stack.peek());
		
		stack.pop();
		
		System.out.println(stack.peek());
	}
}
