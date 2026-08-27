package datastructures.arrays;

public class ReverseArray {
	//printArray method
	public static void printArray(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	
	public static void reverse(int[] numbers, int start, int end) {
		while (start < end) {
			int temp = numbers[start];
			numbers[start] = numbers[end];
			numbers[end] = temp;
			start++;
			end--;
		}
	}
	
	public static void main(String[] args) {
		int[] numbers = {10, 20, 40, 30, 50, 60};
		
		printArray(numbers);
		
		reverse(numbers, 0, numbers.length - 1);
		
		printArray(numbers);
	}

}
