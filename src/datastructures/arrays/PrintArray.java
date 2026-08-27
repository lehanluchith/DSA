package datastructures.arrays;

public class PrintArray {
	
	//printArray method
	public void printArray(int[] arr) {
		int n = arr.length;
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		PrintArray myArr = new PrintArray();
		
		int[] arr = new int[5];
		arr[0] = 10;
		arr[1] = 20;
		arr[2] = 30;
		arr[3] = 40;
		arr[4] = 50;
		
		myArr.printArray(arr);
		
		int[] num = {5, 10, 15, 20, 25};
		myArr.printArray(num);
	}
}

