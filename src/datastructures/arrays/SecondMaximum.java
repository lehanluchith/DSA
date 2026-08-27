package datastructures.arrays;

public class SecondMaximum {
	
	public int findSeconMax(int[] arr) {
		int max = Integer.MIN_VALUE;  //32 bit integer - most negative value (-2147483648)
		int secondMax = Integer.MIN_VALUE;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				secondMax = max;
				max = arr[i];
				
			} else if (arr[i] > secondMax && arr[i] != max) {
				secondMax = arr[i];
			}
		}
		return secondMax;
	}
	
	public static void main(String[] args) {
		int[] arr = {12, 34, 2, 34, 33, 1};
		
		SecondMaximum secondMaxArr = new SecondMaximum();
		
		System.out.println("Second maximum: " + secondMaxArr.findSeconMax(arr));
	}

}
