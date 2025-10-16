// Define the TreeNode class
class TreeNode {
    int val;
    TreeNode left, right;

    public TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

// Define the BinaryTree class
public class BinaryTree {
    TreeNode root;

    public BinaryTree() {
        root = null;
    }

    // Insert node into the binary tree (for demo, insert as BST)
    public TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            root = new TreeNode(val);
            return root;
        }

        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        }
        // If val == root.val, do nothing (no duplicates)
        return root;
    }

    // Inorder traversal (Left, Root, Right)
    public void inorder(TreeNode root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.val + " ");
            inorder(root.right);
        }
    }

    // Search for a value in the tree (returns true if found)
    public boolean search(TreeNode root, int val) {
        if (root == null) return false;

        if (root.val == val) return true;
        else if (val < root.val) return search(root.left, val);
        else return search(root.right, val);
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Insert nodes
        tree.root = tree.insert(tree.root, 50);
        tree.root = tree.insert(tree.root, 30);
        tree.root = tree.insert(tree.root, 70);
        tree.root = tree.insert(tree.root, 20);
        tree.root = tree.insert(tree.root, 40);
        tree.root = tree.insert(tree.root, 60);
        tree.root = tree.insert(tree.root, 80);

        // Inorder traversal
        System.out.print("Inorder traversal: ");
        tree.inorder(tree.root);
        System.out.println();

        // Search values
        System.out.println("Search 40: " + tree.search(tree.root, 40)); // true
        System.out.println("Search 25: " + tree.search(tree.root, 25)); // false
    }
}
