package datastructures.stacks;

public class ValidParentheses {
	 private char[] stackArr;
	 private int top;
	 private int capacity;
	 
	 //constructor
	 public ValidParentheses(int capacity) {
		 this.capacity = capacity;
		 this.stackArr = new char[capacity];
		 this.top = -1;
	 }
	 
	 //default constructor
	 public ValidParentheses() {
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
	 public void push(char c) {
		 if (isFull()) {
			 throw new RuntimeException("Stack overflow!");
		 }
		 stackArr[++top] = c;
	 }
	 
	 //pop method
	 public char pop() {
		 if (isEmpty()) {
			 throw new RuntimeException("Stack underflow!");
		 }
		 return stackArr[top--];
	 }
	 
	 //peek method
	 public char peek() {
		 if (isEmpty()) {
			 throw new RuntimeException("Stack is empty!");
		 }
		 return stackArr[top];
	 }
	 
	 //isValid method
	 public static boolean isValid(String s) {
		 if (s == null) {
			 return false;
		 }
		 
		 //initialize custom stack instance
		 ValidParentheses stack = new ValidParentheses(s.length());
		 
		 for (char c : s.toCharArray()) {
			 //if character is an opening bracket, push to stack
			 if (c == '(' || c == '{' || c == '[') {
				 stack.push(c);
				 
			 } else {
				 if (stack.isEmpty()) {
					 return false;
					 
				 } else {
					 char top = stack.peek();
					 
					 //check if current closing bracket matches top opening bracket
					 if ((c == ')' && top == '(') || (c == '}' && top == '{') || (c == ']' && top == '[')) {
						 stack.pop();  //valid pair found
						 
					 } else {
						 return false;  //mismatched bracket type
					 }
				 }
			 }
		 }
		 return stack.isEmpty();  //all open brackets were matched and popped
	 }
	 
	 public static void main(String[] args) {
		 
		 String test1 = "{()}";
		 String test2 = "{]}";
		 String test3 = "{()";
		 
		 System.out.println("\"" + test1 + "\" >> Output: " + isValid(test1));
		 System.out.println("\"" + test2 + "\" >> Output: " + isValid(test2));
		 System.out.println("\"" + test3 + "\" >> Output: " + isValid(test3));
	 }
}
