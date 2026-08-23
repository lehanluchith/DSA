package trees.binarytrees;

import java.util.LinkedList;
import java.util.Queue;

public class BTMaxNode {
	private TreeNode root;
	
	private class TreeNode {
		private TreeNode left;
		private TreeNode right;
		private int data;
		
		public TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}
	
	//insert method
	public void insert(int data) {
		TreeNode newNode = new TreeNode(data);
		if (root == null) {
			root = newNode;
			return;
		}
		
		Queue<TreeNode> queue = new LinkedList<>();
		queue.add(root);
		
		while (!queue.isEmpty()) {
			TreeNode current = queue.poll();
			
			if (current.left == null) {
				current.left = newNode;
				break;
				
			} else {
				queue.add(current.left);
			}
			
			if (current.right == null) {
				current.right = newNode;
				break;
				
			} else {
				queue.add(current.left);
			}
			
			if (current.right == null) {
				current.right = newNode;
				break;
				
			} else {
				queue.add(current.right);
			}
		}
	}
	
	//public helper method
	public int findMaxNode() {
		return findMaxNodeRecursive(this.root);
	}
	
	//recursive method to find the maximum value
	private int findMaxNodeRecursive(TreeNode node) {
		//empty node returns the lowest possible integer value
		if (node == null) return Integer.MIN_VALUE;
		
		//recursively find max in left and right subtrees
		int leftMax = findMaxNodeRecursive(node.left);
		int rightMax = findMaxNodeRecursive(node.right);
		
		//return the maximum among current node, left max, and right max
		return Math.max(node.data, Math.max(leftMax, rightMax));
	}
	
	
	public static void main(String[] args) {
		BTMaxNode tree = new BTMaxNode();
		
		int[] nodes = {1, 2, 3, 8, 5, 6, 10};
		
		for (int data : nodes) {
			tree.insert(data);
		}
		
		System.out.println("Maximum value in binary tree: " + tree.findMaxNode());
	}
}
