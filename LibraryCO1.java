import java.util.Scanner;

class Node {
    int bookId;
    String title;
    Node left, right;
    int height;

    Node(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
        height = 1;
    }
}

class AVLTree {
    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int bookId, String title) {

        if (node == null)
            return new Node(bookId, title);

        if (bookId < node.bookId)
            node.left = insert(node.left, bookId, title);
        else if (bookId > node.bookId)
            node.right = insert(node.right, bookId, title);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && bookId < node.left.bookId)
            return rightRotate(node);

        // RR
        if (balance < -1 && bookId > node.right.bookId)
            return leftRotate(node);

        // LR
        if (balance > 1 && bookId > node.left.bookId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && bookId < node.right.bookId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Node minValueNode(Node node) {
        Node current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    Node delete(Node root, int bookId) {

        if (root == null)
            return root;

        if (bookId < root.bookId)
            root.left = delete(root.left, bookId);

        else if (bookId > root.bookId)
            root.right = delete(root.right, bookId);

        else {

            if ((root.left == null) || (root.right == null)) {

                Node temp = null;

                if (root.left != null)
                    temp = root.left;
                else
                    temp = root.right;

                if (temp == null) {
                    root = null;
                } else {
                    root = temp;
                }
            } else {

                Node temp = minValueNode(root.right);

                root.bookId = temp.bookId;
                root.title = temp.title;

                root.right = delete(root.right, temp.bookId);
            }
        }

        if (root == null)
            return root;

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int balance = getBalance(root);

        // LL
        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        // LR
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // RR
        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        // RL
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    Node search(Node root, int bookId) {

        if (root == null || root.bookId == bookId)
            return root;

        if (bookId < root.bookId)
            return search(root.left, bookId);

        return search(root.right, bookId);
    }

    void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.println("Book ID: " + root.bookId +
                    " | Title: " + root.title);
            inorder(root.right);
        }
    }
}

public class Co1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AVLTree tree = new AVLTree();

        while (true) {

            System.out.println("\n===== SMART LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Delete Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    tree.root = tree.insert(tree.root, id, title);

                    System.out.println("Book Added Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    Node found = tree.search(tree.root, searchId);

                    if (found != null) {
                        System.out.println("Book Found!");
                        System.out.println("Book ID: " + found.bookId);
                        System.out.println("Title: " + found.title);
                    } else {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    tree.root = tree.delete(tree.root, deleteId);

                    System.out.println("Book Deleted Successfully!");
                    break;

                case 4:
                    System.out.println("\nLibrary Books:");
                    tree.inorder(tree.root);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}