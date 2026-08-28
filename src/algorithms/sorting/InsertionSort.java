package algorithms.sorting;

public class InsertionSort {
	public static void insertionSort(int[] arr) {
		//start from index 1, index 0 is slightly sorted
		for (int i = 1; i < arr.length; i++) {
			int temp = arr[i];
			int j = i - 1;
			
			//shift values greater than temp to the right
			while (j >= 0 && arr[j] > temp) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = temp;  //place temp in correct position
		}
	}
	
	public static void main(String[] args) {
		int[] data = {5, 1, 9, 2, 20, 10, 11};
		
		insertionSort(data);
		System.out.print("Sorted array: ");
		
		for (int val : data) {
			System.out.print(val + " ");
		}
	}
}
