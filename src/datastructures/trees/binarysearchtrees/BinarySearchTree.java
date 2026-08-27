package datastructures.trees.binarysearchtrees;

public class BinarySearchTree {
	private TreeNode root;
	
	private class TreeNode {
		private int data;  //generic type
		private TreeNode left;
		private TreeNode right;
		
		public TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}
	
	public BinarySearchTree() {
		this.root = null;
	}
	
	//insert a value into BST
	public void insert(int data) {
		root = insertRecursive(root, data);
	}
	
	private TreeNode insertRecursive(TreeNode current, int data) {
		if (current == null) return new TreeNode(data);
		
		//traverse left or right based on value comparison
		if (data < current.data) {
			current.left = insertRecursive(current.left, data);
			
		} else if (data > current.data) {
			current.right = insertRecursive(current.right, data);
		}
		return current;  //return unchanged node reference
	}
	
	//delete a value from BST
	public void delete(int data) {
		root = recursiveDelete(root, data);
	}
	
	private TreeNode recursiveDelete(TreeNode current, int data) {
		if (current == null) return null;
		
		//locate node to delete
		if (data < current.data) {
			current.left = recursiveDelete(current.left, data);
			
		} else if (data > current.data) {
			current.right = recursiveDelete(current.right, data);
			
		} else {
			//node has 0 or 1 child
			if (current.left == null) return current.right;
			if (current.right == null) return current.left;
			
			//node has 2 children (find in-order successor)
			current.data = findMin(current.right);
			current.right = recursiveDelete(current.right, current.data);
		}
		return current;
	}
	
	//helper method to find minimum value in subtree
	private int findMin(TreeNode node) {
		int min = node.data;
		while (node.left != null) {
			min = node.left.data;
			node = node.left;
		}
		return min;
	}
	
	//search for a value in BST
	public boolean search(int data) {
		return recursiveSearch(root, data);
	}
	
	private boolean recursiveSearch(TreeNode current, int data) {
		if (current == null) return false;  //root not found
		if (current.data == data) return true;  //root found
		
		//search left or right subtree based on key comparison
		if (data < current.data) {
			return recursiveSearch(current.left, data);
			
		} else {
			return recursiveSearch(current.right, data);
		}
	}
	
	//in-order traversal (prints sorted values)
	public void recursiveInOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		recursiveInOrder(localRoot.left);
		System.out.print(localRoot.data + " ");
		recursiveInOrder(localRoot.right);
	}
	
	public TreeNode getRoot() {
		return root;
	}
	
	public static void main(String[] args) {
		BinarySearchTree bst = new BinarySearchTree();
		bst.insert(5);
		bst.insert(3);
		bst.insert(7);
		bst.insert(1);
		bst.insert(8);
		bst.insert(11);
		bst.insert(2);
		
		System.out.print("Sorted In-Order: ");
		bst.recursiveInOrder(bst.getRoot());
		System.out.println();
		
		System.out.println("Search 1: " + bst.search(1));
		System.out.println("Search 10: " + bst.search(10));
		
		bst.delete(5);
		bst.delete(11);
		
		System.out.print("In-Order after deletions: ");
		bst.recursiveInOrder(bst.getRoot());
		
		
		
	}
}
