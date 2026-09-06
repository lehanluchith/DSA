package algorithms.sorting;

public class RearrangeMaxMinInPlace {
	public static void rearrange(int[] arr) {
		int minIndex = 0;
		int maxIndex = arr.length - 1;
		int maxValue = arr[maxIndex] + 1;  //constant; greater than all elements
		
		//store two values at each index
		for (int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				//even index gets maximum values
				arr[i] += (arr[maxIndex] % maxValue) * maxValue;
				maxIndex--;
				
			} else {
				//odd index gets minimum values
				arr[i] += (arr[minIndex] % maxValue) * maxValue;
				minIndex++;
			}
		}
		//divide each index by constant to extract the final new values
		for (int i = 0; i < arr.length; i++) {
			arr[i] /= maxValue;
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5, 6, 7};
		
		rearrange(arr);
		
		System.out.print("Rearrange Max and Min values in place: ");
		for(int val : arr) {
			System.out.print(val + " ");
		}
	}
}
