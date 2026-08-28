package algorithms.sorting;

public class SelectionSort {
	public static void selectionSort(int[] arr) {
		//move the boundary of unsorted part one by one
		for (int i = 0; i < arr.length - 1; i++) {
			//find the minimum value in unsorted array
			int min = i;
			
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] <  arr[min]) {
					min = j;  //update minimum value
				}
			}
			
			//swap the found minimum value with the first element
			if (min != i) {
				int temp = arr[min];
				arr[min] = arr[i];
				arr[i] = temp;
			}
		}
	}
	
	public static void main(String[] args) {
		int[] data = {5, 1, 9, 2, 20, 10, 11};
		
		selectionSort(data);
		System.out.print("Sorted array: ");
		
		for (int val : data) {
			System.out.print(val + " ");
		}
	}
}
