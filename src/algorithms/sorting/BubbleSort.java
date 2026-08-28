package algorithms.sorting;

public class BubbleSort {
	public static void bubbleSort(int[] arr) {
		int n = arr.length;
		boolean swapped;
		
		for (int i = 0; i < n - 1; i++) {
			swapped = false;
			
			//last i values are already sorted
			for (int j = 0; j < n - 1 - i; j++) {
				
				if (arr[j] > arr[j + 1]) {
					//swap adjacent out of order values
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					
					swapped = true;
				}
			}
			if (!swapped) break;  //if no values were swapped
		}	
	}
	
	public static void main(String[] args) {
		int[] data = {5, 1, 9, 2, 20, 10, 11};
		
		bubbleSort(data);
		System.out.print("Sorted array: ");
		
		for (int val : data) {
			System.out.print(val + " ");
		}
	}
}
