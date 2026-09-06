package algorithms.sorting;

public class SquaresOfSortedArray {
	public static int[] sortedSquares(int[] arr) {
		int n = arr.length;
		int[] result = new int[n];
		
		int left = 0;
		int right = n - 1;
		
		//fill the result array from right to left
		for (int i = n - 1; i >= 0; i--) {
			if (Math.abs(arr[left]) > Math.abs(arr[right])) {
				result[i] = arr[left] * arr[left];
				left++;
				
			} else {
				result[i] = arr[right] * arr[right];
				right--;
			}
		}
		return result;
	}
	
	public static void main(String[] args) {
		int[] nums = {-4, -3, -1, 0, 3, 10};
		
		int[] result = sortedSquares(nums);
		
		System.out.print("Squares of the sorted array: ");
		for (int num : result) {
			System.out.print(num + " ");
		}
	}
}
