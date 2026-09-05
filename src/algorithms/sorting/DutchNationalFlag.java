package algorithms.sorting;

public class DutchNationalFlag {
	public static void threeNumberSort(int[] arr) {
		int i = 0;
		int j = 0;
		int k = arr.length - 1;
		
		while (i <= k) {
			if (arr[i] == 0) {
				//swap values and increment i and j
				swap(arr, i, j);
				i++;
				j++;
				
			} else if (arr[i] == 1) {
				i++;  //1 is in relative correct place. increment i
				
			} else if (arr[i] == 2) {
				//swap values and decrement k. keep i in place to inspect the newly swapped value
				swap(arr, i, k);
				k--;
			}
		}
	}
	
	private static void swap(int[] arr, int v1, int v2) {
		int temp = arr[v1];
		arr[v1] = arr[v2];
		arr[v2] = temp;
	}
	
	public static void main(String[] args) {
		int[] arr = {2, 0, 2, 2, 0, 1, 1, 0, 1, 2};
		
		threeNumberSort(arr);
		
		System.out.print("Dutch National Flag Problem (sorted): ");
		for (int val : arr) {
			System.out.print(val + " ");
		}
	}
}
