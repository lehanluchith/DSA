package algorithms.sorting;

public class SortedArraysMerge {
	public static int[] mergeArrays(int[] arr1, int[] arr2) {
		int[] result = new int[arr1.length + arr2.length];
		
		int i = 0;  //pointer for arr1
		int j = 0;  //pointer for arr2
		int k = 0;  //pointer for result array
		
		//compare values from both arrays and add the smaller one
		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] <= arr2[j]) {
				result[k] = arr1[i];
				i++;
				
			} else {
				result[k] = arr2[j];
				j++;
			}
			k++;
		}
		
		//add remaining values of arr1, if any
		while (i < arr1.length) {
			result[k] = arr1[i];
			i++;
			k++;
		}
		
		//add remaining values of arr2, if any
		while (j < arr2.length) {
			result[k] = arr2[j];
			j++;
			k++;
		}
		return result;
	}
	
	public static void main(String[] args) {
		int[] arr1 = {2, 5, 7, 8};
		int[] arr2 = {1, 3, 4, 9, 10};
		
		int[] mergedArr = mergeArrays(arr1, arr2);
		System.out.print("Merged array: ");
		
		for (int val : mergedArr) {
			System.out.print(val + " ");
		}
	}
}
