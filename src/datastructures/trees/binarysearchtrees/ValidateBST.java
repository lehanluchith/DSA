package datastructures.trees.binarysearchtrees;

public class ValidateBST {
	
	private static class TreeNode {
		private int data;
		private TreeNode left;
		private TreeNode right;
		
		public TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}
	
	//recursive range validation
	public boolean isValidBST(TreeNode root) {
		return validate(root, null, null);
	}
	
	private boolean validate(TreeNode root, Integer min, Integer max) {
		if (root == null) return true;  //an empty tree is a valid BST
		
		// check current root breaks min or max bound
		if ((min != null && root.data <= min) || (max != null && root.data >= max)) {
			return false;
		}
		
		//left sub-tree must be < root.data and right sub-tree must be > root.data
		return validate(root.left, min, root.data) && validate(root.right, root.data, max);
	}
	
	public static void main(String[] args) {
		ValidateBST validator = new ValidateBST();
		
		TreeNode root1 = new TreeNode(6);
		root1.left = new TreeNode(4);
		root1.right = new TreeNode(8);
		
		root1.left.left = new TreeNode(2);
		root1.left.right = new TreeNode(5);
		
		root1.right.left = new TreeNode(7);
		root1.right.right = new TreeNode(9);
		
		System.out.println("Is root1 a valid BST: " + validator.isValidBST(root1));
		
		TreeNode root2 = new TreeNode(5);
		root2.left = new TreeNode(1);
		root2.right = new TreeNode(4);
		
		root2.right.left = new TreeNode(3);
		root2.right.right = new TreeNode(6);
		
		System.out.println("Is root2 a valid BST: " + validator.isValidBST(root2));
	}
}
