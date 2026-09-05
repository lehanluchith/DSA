package algorithms.sorting;

public class MergeSort {
	public static void mergeSort(int[] arr, int left, int right) {
		if (left < right) {
			//find mid to prevent integer overflow
			int mid = left + (right - left) / 2;
			
			//sort left and right halves
			mergeSort(arr, left, mid);
			mergeSort(arr, mid + 1, right);
			
			//merge the sorted halves
			merge(arr, left, mid, right);
		}
	}
	
	private static void merge(int[] arr, int left, int mid, int right) {
		//sizes of two sub-arrays to be merged
		int n1 = mid - left + 1;
		int n2 = right - mid;
		
		//temporary arrays
		int[] tempLeft = new int[n1];
		int[] tempRight = new int[n2];
		
		//copy data to temporary arrays
		for (int i = 0; i < n1; i++) {
			tempLeft[i] = arr[left + i];
		}
		for (int j = 0; j < n2; j++) {
			tempRight[j] = arr[mid + 1 + j];
		}
		
		//merge the temporary arrays back into original array
		int i = 0;
		int j = 0;
		int k = left;
		
		while (i < n1 && j < n2) {
			if (tempLeft[i] <= tempRight[j]) {
				arr[k] = tempLeft[i];
				i++;
				
			} else {
				arr[k] = tempRight[j];
				j++;
			}
			k++;
		}
		
		//copy remaining values of tempLeft, if any
		while (i < n1) {
			arr[k] = tempLeft[i];
			i++;
			k++;
		}
		
		//copy remaining values of tempRight, if any
		while (j < n2) {
			arr[k] = tempRight[j];
			j++;
			k++;
		}
	}
	
	public static void main(String[] args) {
		int[] data = {5, 1, 9, 2, 20, 10, 11};
		
		mergeSort(data, 0, data.length - 1);
		
		System.out.print("Sorted array: ");
		for (int val : data) {
			System.out.print(val + " ");
		}
	}
}
