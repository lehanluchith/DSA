package algorithms.sorting;

public class QuickSort {
	public static void quickSort(int[] arr, int low, int high) {
		if (low < high) {
			int p = partition(arr, low, high);  //p is now at the correct position
			
			//recursively sort values before and after partition
			quickSort(arr, low, p - 1);
			quickSort(arr, p + 1, high);
		}
	}
	
	private static int partition(int[] arr, int low, int high) {
		int pivot = arr[high];  //takes last value as pivot
		int i = (low - 1);  //index of smaller value
		
		for (int j = low; j < high; j++) {
			//if current value is smaller than or equal to pivot
			if (arr[j] <= pivot) {
				i++;
				
				//move value to the left side
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		//move pivot after smaller values
		int temp = arr[i + 1];
		arr[i + 1] = arr[high];
		arr[high] = temp;
		
		return i + 1;  //position of pivot
	}
	
	public static void main(String[] args) {
		int[] data = {5, 1, 9,2, 20, 10, 11};
		
		quickSort(data, 0, data.length - 1);
		
		System.out.print("Sorted array: ");
		for (int val : data) {
			System.out.print(val + " ");
		}
		
	}
}
