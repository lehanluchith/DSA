package datastructures.trees.avltrees;

public class AVLTree {
	
	//node structure
	private class AVLNode {
		int data;
		int height;
		AVLNode left;
		AVLNode right;
		
		AVLNode(int data) {
			this.data = data;
			this.height = 1;  //new nodes are created at height 1
			this.left = null;
			this.right = null;
		}
	}
	
	private AVLNode root;
	
	//Helper Methods
	//returns height
	private int height(AVLNode node) {
		return node == null ? 0 : node.height;  // 0 if node is null
	}
	
	//returns balance factor = left height - right height
	private int getBalance(AVLNode node) {
		return node == null ? 0 : height(node.left) - height(node.right);
	}
	
	//recalculate height based on child heights
	private void updateHeight(AVLNode node) {
		node.height = 1 + Math.max(height(node.left), height(node.left));
	}
	
	public AVLNode getRoot() {
		return root;
	}
	
	//Rotations
	//right rotate subtree (fixes left-heavy case)
	private AVLNode rotateRight(AVLNode node) {
		AVLNode leftChild = node.left;
		AVLNode temp = leftChild.right;
		
		//perform rotation
		leftChild.right = node;
		node.left = temp;
		
		//recalculate heights
		updateHeight(node);
		updateHeight(leftChild);
		
		return leftChild;  //new root of subtree
	}
	
	//left rotate subtree (fixes right-heavy case)
	private AVLNode rotateLeft(AVLNode node) {
		AVLNode rightChild = node.right;
		AVLNode temp = rightChild.left;
		
		//perform rotation
		rightChild.left = node;
		node.right = temp;
		
		//recalculate heights
		updateHeight(node);
		updateHeight(rightChild);
		
		return rightChild;  //new root of subtree
	}
	
	//insert method
	public void insert(int data) {
		root = insertRecursive(root, data);
	}
	
	private AVLNode insertRecursive(AVLNode node, int data) {
		//standard BST insertion
		if (node == null) return new AVLNode(data);
		
		if (data < node.data) {
			node.left = insertRecursive(node.left, data);
			
		} else if (data > node.data) {
			node.right = insertRecursive(node.right, data);
			
		} else {
			return node;  //duplicate data are ignored
		}
		
		updateHeight(node);  //recalculate height
		int balance = getBalance(node);  //get balance factor
		
		//handle imbalance: Left-Left case
		if (balance > 1 && data < node.left.data) {
			return rotateRight(node);
		}
		
		//handle imbalance: Right-Right case
		if (balance < -1 && data > node.right.data) {
			return rotateLeft(node);
		}
		
		//handle imbalance: Left-Right case
		if (balance > 1 && data > node.left.data) {
			node.left = rotateLeft(node.left);
			return rotateRight(node);
		}
		
		//handle imbalance: Right-Left case
		if (balance < -1 && data < node.right.data) {
			node.right = rotateRight(node.right);
			return rotateLeft(node);
		}
		return node;
	}
	
	//delete method
	public void delete(int data) {
		root = deleteRecursive(root, data);
	}
	
	private AVLNode deleteRecursive(AVLNode node, int data) {
		//standard BST deletion
		if (node == null) return node;
		
		if (data < node.data) {
			node.left = deleteRecursive(node.left, data);
			
		} else if (data > node.data) {
			node.right = deleteRecursive(node.right, data);
			
		} else {
			if (node.left == null || node.right == null) {
				node = (node.left == null) ? node.right : node.left;
				
			} else {
				AVLNode successor = findMinNode(node.right);
				node.data = successor.data;
				node.right = deleteRecursive(node.right, successor.data);
			}
		}
		
		if (node == null) {
			return node;
		}
		
		updateHeight(node);  //recalculate height
		int balance = getBalance(node);  //get balance factor
		
		//handle imbalance: Left-Left case
		if (balance > 1 && getBalance(node.left) >= 0) {
			return rotateRight(node);
		}
		
		//handle imbalance: Right-Right case
		if (balance < -1 && getBalance(node.right) <= 0) {
			return rotateLeft(node);
		}
		
		//handle imbalance: Left-Right case
		if (balance > 1 && getBalance(node.left) < 0) {
			node.left = rotateLeft(node.left);
			return rotateRight(node);
		}
		
		//handle imbalance: Right-Left case
		if (balance < -1 && getBalance(node.right) > 0) {
			node.right = rotateRight(node.right);
			return rotateLeft(node);
		}
		return node;
	}
	
	//search method (returns true if key exists)
	public boolean search(int data) {
		return searchRecursive(root, data);
	}
	
	private boolean searchRecursive(AVLNode node, int data) {
		if (node == null) return false;
		if (node.data == data) return true;
		return data < node.data ? searchRecursive(node.left, data) : searchRecursive(node.right, data);
	}
	
	//findMin method (left-most node)
	public Integer findMin() {
		if (root == null) return null;
		return findMinNode(root).data;
	}
	
	private AVLNode findMinNode(AVLNode node) {
		AVLNode current = node;
		
		while (current.left != null) {
			current = current.left;
		}
		return current;
	}
	
	//findMax method (right-most node)
	public Integer findMax() {
		if (root == null) return null;
		
		return findMaxNode(root).data;
	}
	
	private AVLNode findMaxNode(AVLNode node) {
		AVLNode current = node;
		
		while (current.right != null) {
			current = current.right;
		}
		return current;
	}
	
	//in-order traversal (prints sorted values)
	public void recursiveInOrder(AVLNode localRoot) {
		if (localRoot == null) return;
		
		recursiveInOrder(localRoot.left);
		System.out.print(localRoot.data + " ");
		recursiveInOrder(localRoot.right);
	}
	
	
	public static void main(String[] args) {
		AVLTree tree = new AVLTree();
		tree.insert(5);
		tree.insert(9);
		tree.insert(3);
		tree.insert(8);
		tree.insert(7);
		tree.insert(1);
		tree.insert(2);
		tree.insert(11);
		
		System.out.print("Sorted in-order: ");
		tree.recursiveInOrder(tree.getRoot());
		System.out.println();
		
		
		System.out.println("Minimum Value: " + tree.findMin());
		System.out.println("Maximum Value: " + tree.findMax());
		System.out.println("Search 8: " + tree.search(8));
		
		tree.delete(2);
		System.out.print("Sorted in-order after deleting 2: ");
		tree.recursiveInOrder(tree.getRoot());
		System.out.println();
		
	}
}
