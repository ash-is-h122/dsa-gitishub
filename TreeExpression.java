import java.util.Scanner;
class TreeNode{
	int data;
	TreeNode left , right;
	

	
	TreeNode(int data){
		this.data = data;
		this.left = this.right=null;
	}
}

class TreeExpression{
	public static void main(String[] args){
		
		
		TreeNode root = new TreeNode();
		root.left = new TreeNode(3);
		root.right= new TreeNode();
		root.right.left = new TreeNode(5);
		root.right.right = new TreeNode(6);
		
		System.out.println(root.data);
		System.out.println(root.left.data);
		System.out.println(root.right.data);
		System.out.println(root.right.left.data);
		System.out.println(root.right.right.data);
	}
}