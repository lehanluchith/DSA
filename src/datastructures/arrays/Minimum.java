package datastructures.arrays;

public class Minimum {
	
	//findMin method
	public int findMin(int[] arr) {
		
		if (arr == null || arr.length == 0) {
			throw new IllegalArgumentException("Invalid input.");
		}
		
		int min = arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}
	
	public static void main (String[] args) {
		int[] arr = {5, 8, 3, 16, 1, 9};
		
		Minimum minArr = new Minimum();
		
		System.out.println("Minimum value: " + minArr.findMin(arr));
		
	}

}
