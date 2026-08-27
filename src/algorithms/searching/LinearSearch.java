package algorithms.searching;

public class LinearSearch {
	public static int linearSearch(int[] arr, int target) {
		if (arr == null || arr.length == 0) {
			return -1;
		}
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				return i;  //target found
			}
		}
		return -1;  //target not found
	}
	
	public static void main(String[] args) {
		int[] numbers = {5, 1, 9, 2, 10, 11, 20};
		int target = 20;
		int resultIndex = linearSearch(numbers, target);
		
		if (resultIndex != -1) {
			System.out.println("Element found at index: " + resultIndex);
			
		} else {
			System.out.println("Element not found in the array.");
		}
	}
}
