public class BinarySearchTree {

    public static TreeNode addNode(TreeNode root, int data) {
        if (root == null) {
            return new TreeNode(data);
        }

        if (data < root.data) {
            root.left = addNode(root.left, data);
        } else {
            root.right = addNode(root.right, data);
        }

        return root;
    }

    public static void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static boolean searchNode(TreeNode root, int target) {
        if (root == null) {
            return false;
        }

        if (root.data == target) {
            return true;
        }

        if (target < root.data) {
            return searchNode(root.left, target);
        } else {
            return searchNode(root.right, target);
        }
    }

    public static void main(String[] args) {
        TreeNode r = addNode(null, 50);
        addNode(r, 30);
        addNode(r, 40);
        addNode(r, 60);
        addNode(r, 20);
        addNode(r, 70);

        inorder(r);
    }

    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;
  
        TreeNode(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
}
