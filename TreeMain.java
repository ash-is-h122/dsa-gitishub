class TreeNode{
	int data;
	TreeNode left , right;
	

	
	TreeNode(int data){
		this.data = data;
		this.left = this.right=null;
	}
}

class TreeMain{
	public static void main(String[] args){
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.left.left = new TreeNode(4);
		root.left.left.left = new TreeNode(8);
		root.left.left = new TreeNode(9);
		root.left.right = new TreeNode(5);

		
		System.out.println(root.data);
		System.out.println(root.left.data);
		System.out.println(root.right.data);
		System.out.println(root.left.right.data);
		System.out.println(root.left.left.data);
	}
}