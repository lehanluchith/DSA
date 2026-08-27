package datastructures.trees.binarytrees;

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
		return recursiveFindMaxNode(this.root);
	}
	
	//recursive method to find the maximum value
	private int recursiveFindMaxNode(TreeNode node) {
		//empty node returns the lowest possible integer value
		if (node == null) return Integer.MIN_VALUE;
		
		//recursively find max in left and right subtrees
		int leftMax = recursiveFindMaxNode(node.left);
		int rightMax = recursiveFindMaxNode(node.right);
		
		//return the maximum among current node, left max, and right max
		return Math.max(node.data, Math.max(leftMax, rightMax));
	}
	
	
	public static void main(String[] args) {
		BTMaxNode tree = new BTMaxNode();
		
		tree.insert(1);
		tree.insert(2);
		tree.insert(3);
		tree.insert(8);
		tree.insert(5);
		tree.insert(6);
		tree.insert(10);
		
		System.out.println("Maximum value in binary tree: " + tree.findMaxNode());
	}
}
