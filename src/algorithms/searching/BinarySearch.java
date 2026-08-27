package algorithms.searching;

public class BinarySearch {
	public static int binarySearch(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;
		
		while (left <= right) {
			int mid = left + (right - left) / 2;  //avoid potential overflow compared to (left + right) / 2
			
			if (arr[mid] == target) {
				return mid;  //target found
			}
			
			if (arr[mid] < target) {
				left = mid + 1;  //target is in right half
				
			} else {
				right = mid - 1;  //target is in left half
			}
		}
		return -1;  //target not found
	}
	
	public static void main(String[] args) {
		int[] numbers = {1, 10, 20, 47, 67, 88, 99};
		int target = 67;
		int resultIndex = binarySearch(numbers, target);
		
		if (resultIndex != -1) {
			System.out.println("Element found at index: " + resultIndex);
			
		} else {
			System.out.println("Element not found.");
		}
	}
}
