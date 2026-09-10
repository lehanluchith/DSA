package datastructures.hashing;

public class ContainsDuplicate {
	private static class HashNode {
		final int value;
		HashNode next;
		
		HashNode(int value) {
			this.value = value;
			this.next = null;
		}
	}
	
	private HashNode[] buckets;
	private int capacity;
	private int size;
	
	//constructor
	public ContainsDuplicate(int capacity) {
		this.capacity = capacity;
		this.buckets = new HashNode[capacity];
		this.size = 0;
	}
	
	//modular hash function
	private int getBucketIndex(int value) {
		return Math.abs(value) % capacity;
	}
	
	
	//add method - returns true if inserted, false if already present
	public boolean add(int value) {
		int index = getBucketIndex(value);
		HashNode current = buckets[index];
		
		//traverse the chain
		while (current != null) {
			if (current.value == value) {
				return false;   //value already exists in set
			}
			current = current.next;
		}
		//value not found; insert new node at the head of the chain
		HashNode newNode = new HashNode(value);
		newNode.next = buckets[index];
		buckets[index] = newNode;
		size++;
		return true;  //added successfully
	}
	
	//return total elements stored
	public int size() {
		return size;
	}
	
	public static boolean containsDuplicate(int[] nums) {
		ContainsDuplicate set = new ContainsDuplicate(nums.length);
		
		for (int num : nums) {
			//set.add() returns false if the element was already added
			if (!set.add(num)) {
				return true;  //duplicate found
			}
		}
		return false;  //all values are unique
	}
	
	public static void main(String[] args) {
		
		int[] numbers1 = {1, 2, 3, 1};
		int[] numbers2 = {1, 2, 3, 4};
		
		System.out.println("Contains duplicate in Array numbers1: " + containsDuplicate(numbers1));
		System.out.println("Contains duplicate in Array numbers2: " + containsDuplicate(numbers2));
	}
}
