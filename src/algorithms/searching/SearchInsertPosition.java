package algorithms.searching;

public class SearchInsertPosition {
	public static int searchInsert(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;
		
		while (left <= right) {
			int mid = left + (right - left) / 2;
			
			if (arr[mid] == target) {
				return mid;  //target found
				
			} else if (arr[mid] < target) {
				left = mid + 1;  //target is in the right half
				
			} else {
				right = mid - 1;  //target is in the left half
			}
		}
		return left;  //left points to the correct insertion index
	}
	
	public static void main(String[] args) {
		int[] nums = {1, 3, 5, 7};
		
		System.out.println("Found or insert at index: " + searchInsert(nums, 5));
		System.out.println("Found or insert at index: " + searchInsert(nums, 2));
		System.out.println("Found or insert at index: " + searchInsert(nums, 8));
		System.out.println("Found or insert at index: " + searchInsert(nums, 0));
	}
}
