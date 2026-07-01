class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
    }
}

public class BSTMinMax {

    public static void findMinMax(TreeNode root) {

        if (root == null) {
            return;
        }

        TreeNode temp = root;

        // Find Minimum
        while (temp.left != null) {
            temp = temp.left;
        }
        int min = temp.data;

        // Reset temp to root
        temp = root;

        // Find Maximum
        while (temp.right != null) {
            temp = temp.right;
        }
        int max = temp.data;

        System.out.println("[" + min + ", " + max + "]");
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(50);
        root.left = new TreeNode(30);
        root.right = new TreeNode(70);
        root.left.left = new TreeNode(20);
        root.left.right = new TreeNode(40);
        root.right.right = new TreeNode(90);

        findMinMax(root);
    }
}   