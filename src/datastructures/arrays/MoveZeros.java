package datastructures.arrays;

public class MoveZeros {
	
	//printArray method
	public void printArray(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	
	//swapZero method
	public void swapZero(int[] arr) {
		int j = 0;  //focus on zeroth elements
		
		for (int i = 0; i < arr.length; i++) {  //integer i will focus on non-zero elements
			if (arr[i] != 0 && arr[j] == 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
			if (arr[j] != 0) {
				j++;
			}
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {8, 1, 0, 2, 1, 0, 3};
		
		MoveZeros myArr = new MoveZeros();
		myArr.printArray(arr);
		
		myArr.swapZero(arr);
		myArr.printArray(arr);
	}
}
