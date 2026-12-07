package org.example;

public class Main {
    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    static class BST {
        Node root;

        Node insert(Node root, int value) {
             if (root == null) {
                 return new Node(value);
             }

             if (value < root.data) {
                 root.left = insert(root.left, value);
             }
             else if (value > root.data) {
                 root.right = insert(root.right, value);
             }

             return root;
        }

        void inorder(Node root) {
            if (root != null) {
                inorder(root.left);
                System.out.print(root.data + " ");
                inorder(root.right);
            }
        }
        public static void main(String[] args) {

            BST tree = new BST();

            int[] numbers = {50, 70, 60, 20, 90, 10, 40, 100};

            for (int number : numbers) {
                tree.root = tree.insert(tree.root, number);

            }

            System.out.println("Binary Search Tree");
            tree.inorder(tree.root);
        }
    }
}
