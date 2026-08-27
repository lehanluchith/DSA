package datastructures.stacks;

import java.util.EmptyStackException;

public class StringReverse {
	private int top;
	private char[] stackArr;
	private int capacity;
	
	//constructor
	public StringReverse(int capacity) {
		this.capacity = capacity;
		this.stackArr = new char[capacity];
		this.top = -1;
	}
	
	public StringReverse() {
		this(10);
	}
	
	//isEmpty method
	public boolean isEmpty() {
		return top == -1;
	}
	
	//isFull method
	public boolean isFull() {
		return top == capacity - 1;
	}
	
	//push method
	public void push(char data) {
		if (isFull()) {
			throw new RuntimeException("Stack is full!");
		}
		top++;
		stackArr[top] = data;
	}
	
	//pop method
	public char pop() {
		if (isEmpty()) {
			throw new EmptyStackException();
		}
		char temp = stackArr[top];
		top--;
		return temp;
	}
	
	//reverse method
	public static String reverse(String str) {
		StringReverse stack = new StringReverse(str.length());
		char[] chars = str.toCharArray();
		
		//push all characters onto the stack
		for (char ch : chars) {
			stack.push(ch);
		}
		//pop characters back into the array (reverse order)
		for (int i = 0; i < str.length(); i++) {
			chars[i] = stack.pop();
		}
		return new String(chars);  //convert the reversed array back to string
	}
	
	public static void main(String[] args) {
		String str = "ABCDE";
		System.out.println("Original: " + str);
		
		System.out.println("After reversed: " + reverse(str));
	}
}
