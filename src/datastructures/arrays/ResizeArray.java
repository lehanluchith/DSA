package datastructures.arrays;

public class ResizeArray {
	
	//printArray method
	public void printArray(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	
	//resize method
	public int[] resize(int[] arr, int size) {
		int[] temp = new int[size];
		
		for (int i = 0; i < arr.length; i++) {
			temp[i] = arr[i];
		}
		return temp;
	}
	
	public static void main(String[] args) {
		ResizeArray myArr = new ResizeArray();
		
		int[] arr = {5, 1, 2, 8, 9, 10};
		myArr.printArray(arr);
		System.out.println("The size of the original array: " + arr.length);
		
		arr = myArr.resize(arr, 10);
		myArr.printArray(arr);
		System.out.println("The size of the resized array: " + arr.length);
	}
}

