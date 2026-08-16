package trees.binarytrees;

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
	public void preOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		System.out.print(localRoot.data + " ");
		preOrder(localRoot.left);
		preOrder(localRoot.right);
	}
	
	//in-order traversal: left -> root -> right
	public void inOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		inOrder(localRoot.left);
		System.out.print(localRoot.data + " ");
		inOrder(localRoot.right);
	}
	
	//post-order traversal: left -> right -> root
	public void postOrder(TreeNode localRoot) {
		if (localRoot == null) return;
		
		postOrder(localRoot.left);
		postOrder(localRoot.right);
		System.out.print(localRoot.data + " ");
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
		
		int[] nodes = {1, 2, 3, 4, 5, 6, 7};
		
		for (int data : nodes) {
			tree.insert(data);
		}
		
		System.out.print("Pre-order: ");
		tree.preOrder(tree.getRoot());
		System.out.println();
		
		System.out.print("In-order: ");
		tree.inOrder(tree.getRoot());
		System.out.println();
		
		System.out.print("Post-order: ");
		tree.postOrder(tree.getRoot());
		System.out.println();
		
		System.out.print("Level-order: ");
		tree.levelOrder();
		System.out.println();
		
		System.out.println("Tree height: " + tree.height(tree.getRoot()));
	}
}
