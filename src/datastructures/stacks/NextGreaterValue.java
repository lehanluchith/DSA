package datastructures.stacks;

public class NextGreaterValue {
	private int[] stackArr;
	private int top;
	private int capacity;
	
	//constructor
	public NextGreaterValue(int capacity) {
		this.capacity = capacity;
		this.stackArr = new int[capacity];
		top = -1;
	}
	
	//default constructor
	public NextGreaterValue() {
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
	public void push(int value) {
		if (isFull()) {
			throw new RuntimeException("Stack is full!"); 
		}
		top++;
		stackArr[top] = value;
	}
	
	//pop method
	public int pop() {
		if (isEmpty()) {
			throw new RuntimeException("Stack is empty!");
		}
		return stackArr[top--];
	}
	
	//peek method
	public int peek() {
		if (isEmpty()) {
			throw new RuntimeException("Stack is empty!");
		}
		return stackArr[top];
	}
	
	//nextGreaterValue method
	public static int[] nextGreaterValue(int[] arr) {
		if (arr == null) {
			return new int[0];
		}
		int[] result = new int[arr.length];
		//initialize custom stack
		NextGreaterValue stack = new NextGreaterValue(arr.length);
		
		//traverse array right to left
		for (int i = arr.length - 1; i >= 0; i--) {
			
			//remove smaller or equal values from stack
			while (!stack.isEmpty() && stack.peek() <= arr[i]) {
				stack.pop();
			}
			
			//if stack is empty no greater value exists to the right
			if (stack.isEmpty()) {
				result[i] = -1;
			} else {
				result[i] = stack.peek();
			}
			stack.push(arr[i]);  //push current element for comparisons
		}
		return result;
	}
	
	public static void main(String[] args) {
		int[] arr = {4, 7, 3, 8, 1};
		int[] result = nextGreaterValue(arr);
		
		System.out.print("Input Array: ");
		for (int val : arr) {
			System.out.print(val + " ");
		}
		
		System.out.print("\nNext Greater Values: ");
		for (int val : result) {
			System.out.print(val + " ");
		}
	}
}
