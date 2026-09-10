package datastructures.hashing;

public class HashTable {
	
	//HashNode class represents each key-value pair in a chain 
	private static class HashNode {
		final Integer key;
		String value;
		HashNode next;  //reference to the next node in case of collision
		
		HashNode(Integer key, String value) {
			this.key = key;
			this.value = value;
			this.next = null;
		}
	}
	
	private HashNode[] buckets;  //array of bucket heads
	private int capacity;  //total number of buckets
	private int size;  //number of key-value pairs stored
	
	//constructor with custom capacity
	public HashTable(int capacity) {
		this.capacity = capacity;
		this.buckets = new HashNode[capacity];
		this.size = 0;
	}
	
	//default constructor
	public HashTable() {
		this(10);
	}
	
	//return total count of key-value pairs
	public int size() {
		return size;
	}
	
	//isEmpty method
	public boolean isEmpty() {
		return size == 0;
	}
	
	//getBucketIndex method
	private int getBucketIndex(Integer key) {
		if (key == null) return 0;  //null keys go to bucket 0
		return Math.abs(key) % capacity;  //Math.abs handles negative numbers safely
	}
	
	//put method - insert or update a key-value pair
	public void put(Integer key, String value) {
		int index = getBucketIndex(key);
		HashNode current = buckets[index];
		
		//search the chain to see if the key already exists
		while (current != null) {
			if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
				current.value = value;  //key found; update the value
				return;
			}
			current = current.next;
		}
		//key not found; insert new node at the head of the bucket array
		HashNode newNode = new HashNode(key, value);
		newNode.next = buckets[index];
		buckets[index] = newNode;
		size++;
	}
	
	//get method - retrieve the value associated with the key
	public String get(Integer key) {
		int index = getBucketIndex(key);
		HashNode current = buckets[index];
		
		//search the chain for the matching key
		while (current != null) {
			if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
				return current.value;  //key found
			}
			current = current.next;
		}
		return null;  //key not found
	}
	
	//remove method - delete a key-value pair by key
	public String remove(Integer key) {
		int index = getBucketIndex(key);
		HashNode current = buckets[index];
		HashNode previous = null;
		
		//search the chain to locate the key-value pair to delete
		while (current != null) {
			if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
				
				if (previous == null) {
					buckets[index] = current.next;  //remove head pair
					
				} else {
					previous.next = current.next;  //bypass current pair
				}
				size--;
				return current.value;
			}
			previous = current;
			current = current.next;
		}
		return null;  //key not found
	}
	
	//display method
	public void display() {
		for (int i = 0; i < capacity; i++) {
			System.out.print("Bucket " + i + ": -> ");
			HashNode current = buckets[i];
			
			if (current == null) {
				System.out.println("null");
				continue;
			}
			
			while (current != null) {
				System.out.print("{" + current.key + " - " + current.value + "}");
				
				if (current.next != null) {
					System.out.print(" -> ");
				}
				current = current.next;
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		HashTable table = new HashTable(5);
		
		table.put(9, "Harry");
		table.put(144, "Steve");
		table.put(105, "Tom");
		table.put(21, "Harry");
		table.put(6, "Mary");
		table.put(53, "Bob");
		table.put(17, "David");
		
		table.display();
		
		System.out.println("\nNumber of Key-Value pairs: " + table.size);
		
		System.out.println("ID 53: " + table.get(53));
		System.out.println("ID 6: " + table.get(6));
		
		table.put(21, "Sana");
		System.out.println("Updated ID 21: " + table.get(21));
		
		table.remove(17);
		table.remove(6);
		table.remove(144);
		
		System.out.println("\nHash Table after removing some Key-Value pairs: ");
		table.display();
		
	}
}
