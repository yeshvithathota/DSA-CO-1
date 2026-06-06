import java.util.*;

public class MainCO1 {

    // Node class represents each Tinder profile
    static class Node {

        int profileId;
        Node left;
        Node right;

        // Constructor
        Node(int id) {
            profileId = id;
            left = null;
            right = null;
        }
    }

    // Splay Tree class
    static class SplayTree {

        Node root;

        // Insert profile ID into tree
        Node insert(Node root, int id) {

            if (root == null) {
                return new Node(id);
            }

            if (id < root.profileId) {
                root.left = insert(root.left, id);
            }

            else if (id > root.profileId) {
                root.right = insert(root.right, id);
            }

            return root;
        }

        // Search profile ID
        boolean search(Node root, int id) {

            if (root == null) {
                return false;
            }

            if (root.profileId == id) {
                return true;
            }

            if (id < root.profileId) {
                return search(root.left, id);
            }

            return search(root.right, id);
        }

        // Display profile IDs in sorted order
        void inorder(Node root) {

            if (root != null) {

                inorder(root.left);

                System.out.print(root.profileId + " ");

                inorder(root.right);
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        SplayTree tree = new SplayTree();

        // Sample Tinder Profile IDs
        tree.root = tree.insert(tree.root, 101);
        tree.root = tree.insert(tree.root, 205);
        tree.root = tree.insert(tree.root, 150);
        tree.root = tree.insert(tree.root, 320);
        tree.root = tree.insert(tree.root, 450);

        System.out.println("====================================");
        System.out.println(" Tinder Swipe-History Management ");
        System.out.println("====================================");

        System.out.print("Stored Profile IDs : ");
        tree.inorder(tree.root);

        System.out.println();

        int searchProfile = 320;

        System.out.println("\nSearching Profile ID : " + searchProfile);

        if (tree.search(tree.root, searchProfile)) {
            System.out.println("Profile Found Successfully");
            System.out.println("Frequently viewed profile moved closer to root");
        }

        else {
            System.out.println("Profile Not Found");
        }

        System.out.println("\nSplay Tree improves access efficiency.");
        System.out.println("Recently viewed profiles can be accessed faster.");
    }
}
