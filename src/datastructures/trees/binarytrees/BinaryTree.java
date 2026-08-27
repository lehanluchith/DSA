package datastructures.trees.binarytrees;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {
	private TreeNode root;
	
	private class TreeNode {
		private TreeNode left;
		private TreeNode right;
		private int data;  //generic type
		
		public TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}
	
	public BinaryTree() {
		this.root = null;
	}
	
	//insert node in level-order (first available position)
	public void insert(int data) {
		TreeNode newNode = new TreeNode(data);  //create node to be inserted
		
		if (root == null) {
			root = newNode;
			return;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		
		while (!queue.isEmpty()) {
			TreeNode current = queue.poll();  //get front node from queue
			
			//check left child spot
			if (current.left == null) {
				current.left = newNode;  //insert if spot is free
				break;
				
			} else {
				queue.add(current.left);  //enqueue left child to process its children later
			}
			
			//check right child spot
			if (current.right == null) {
				current.right = newNode;  //insert if spot is free
				break;
				
			} else {
				queue.add(current.right);  //enqueue right child to process its children later
			}
		}
	}
	
	//pre-order traversal: root -> left -> right
	//recursive pre-order
	public void recursivePreOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		System.out.print(localRoot.data + " ");
		recursivePreOrder(localRoot.left);
		recursivePreOrder(localRoot.right);
	}
	
	//iterative pre-order
	public void iterativePreOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		Deque<TreeNode> stack = new ArrayDeque<>();
		stack.push(localRoot);
		
		while (!stack.isEmpty()) {
			TreeNode current = stack.pop();
			System.out.print(current.data + " ");
			
			//push right first so left pops first
			if (current.right != null) stack.push(current.right);
			if (current.left != null) stack.push(current.left);
		}
	}
	
	
	//in-order traversal: left -> root -> right
	//recursive in-order
	public void recursiveInOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		recursiveInOrder(localRoot.left);
		System.out.print(localRoot.data + " ");
		recursiveInOrder(localRoot.right);
	}
	
	//iterative in-order
	public void iterativeInOrder(TreeNode localRoot) {
		Deque<TreeNode> stack = new ArrayDeque<>();
		TreeNode current = localRoot;
		
		while (current != null || !stack.isEmpty()) {
			//push left subtree path
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			
			//process node and shift right
			current = stack.pop();
			System.out.print(current.data + " ");
			current = current.right;
		}
	}
	
	
	//post-order traversal: left -> right -> root
	//recursive post-order
	public void recursivePostOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		recursivePostOrder(localRoot.left);
		recursivePostOrder(localRoot.right);
		System.out.print(localRoot.data + " ");
	}
	
	//iterative post-order
	public void iterativePostOrder(TreeNode localRoot) {
		TreeNode current = localRoot;
		TreeNode lastVisit = null;
		Deque<TreeNode> stack = new ArrayDeque<>();
		
		while (current != null || !stack.isEmpty()) {
			//traverse to the leftmost node
			if (current != null) {
				stack.push(current);
				current = current.left;
				
			} else {
				TreeNode peekNode = stack.peek();
				
				//process right child if it exists and has not been visited yet
				if (peekNode.right != null && lastVisit != peekNode.right) {
					current = peekNode.right;
					
				} else {
					System.out.print(peekNode.data + " ");
					lastVisit = stack.pop();
				}
			}
		}
	}
	
	//level-order traversal (BFS)
	public void levelOrder() {
		if (root == null) return;
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		
		while (!queue.isEmpty()) {
			TreeNode current = queue.poll();
			System.out.print(current.data + " ");
			
			if (current.left != null) queue.add(current.left);
			if (current.right != null) queue.add(current.right);
		}
	}
	
	public int height(TreeNode node) {
		if (node == null) return 0;
		
		return 1 + Math.max(height(node.left), height(node.right));
	}
	
	public TreeNode getRoot() {
		return root;
	}
	
	public static void main(String[] args) {
		BinaryTree tree = new BinaryTree();
		
		tree.insert(1);
		tree.insert(2);
		tree.insert(3);
		tree.insert(4);
		tree.insert(5);
		tree.insert(7);
		
		System.out.print("Recursive Pre-order: ");
		tree.recursivePreOrder(tree.getRoot());
		System.out.println();
		
		System.out.print("Iterative Pre-order: ");
		tree.iterativePreOrder(tree.getRoot());
		System.out.println("\n");
		
		
		System.out.print("Recursive In-order: ");
		tree.recursiveInOrder(tree.getRoot());
		System.out.println();
		
		System.out.print("Iterative In-order: ");
		tree.iterativeInOrder(tree.getRoot());
		System.out.println("\n");
		
		
		System.out.print("Recursive Post-order: ");
		tree.recursivePostOrder(tree.getRoot());
		System.out.println();
		
		System.out.print("Iterative Post-order: ");
		tree.iterativePostOrder(tree.getRoot());
		System.out.println("\n");
		
		
		System.out.print("Level-order (BFS): ");
		tree.levelOrder();
		System.out.println("\n");
		
		System.out.println("Tree height: " + tree.height(tree.getRoot()));
	}
}
