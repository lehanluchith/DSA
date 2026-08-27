package datastructures.arrays;

public class RemoveEvenInteger {
	//printArray method
	public static void printArray(int[] arr) {
		int n = arr.length;
		
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}
	
	//removeEven method
	public static int[] removeEven(int[] arr) {
		
		int oddCount = 0;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 != 0) {
				oddCount++;
			}
		}
		int[] oddArray = new int[oddCount];
		int index = 0;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 != 0) {
				oddArray[index] = arr[i];
				index++;
			}
		}
		return oddArray;
	}
	
	public static void main(String[] args) {
		int[] arr = {3, 4, 2, 7, 9, 6, 8, 5};
		
		printArray(arr);
		
		int[] resultArr = removeEven(arr);
		printArray(resultArr);
	}

}
