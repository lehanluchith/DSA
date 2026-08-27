package datastructures.arrays;

public class PalindromeString {
	
	//isPalindrome method
	public boolean isPalindrome(String word) {
		char[] charArr = word.toCharArray();
		
		int start = 0;  //first index
		int end = word.length() - 1;  //last index
		
		while (start < end) {
			if (charArr[start] != charArr[end]) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}
	
	public static void main(String[] args) {
		PalindromeString myString = new PalindromeString();
		
		if (myString.isPalindrome("that")) {
			System.out.println("The string is palindrome.");
			
		} else {
			System.out.println("The string is not palindrome.");
		}
	}
}

