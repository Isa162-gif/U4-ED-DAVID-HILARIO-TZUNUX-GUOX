package com.amilcarsystems.tree.entity;

public class BinaryTree {

    // Hacemos pública la clase interna Node para que pueda ser usada en el Controller
    public static class Node {
        public int value;
        public Node left, right;

        public Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    // Método para obtener la raíz
    public Node getRoot() {
        return root;
    }

    // Agregar un valor al árbol
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node root, int value) {
        if (root == null) {
            root = new Node(value);
            return root;
        }
        if (value < root.value)
            root.left = insertRec(root.left, value);
        else if (value > root.value)
            root.right = insertRec(root.right, value);
        return root;
    }

    // Recorrido InOrden
    public String inOrder() {
        StringBuilder sb = new StringBuilder();
        inOrderRec(root, sb);
        return sb.toString();
    }

    private void inOrderRec(Node root, StringBuilder sb) {
        if (root != null) {
            inOrderRec(root.left, sb);
            sb.append(root.value).append(" ");
            inOrderRec(root.right, sb);
        }
    }

    // Recorrido PreOrden
    public String preOrder() {
        StringBuilder sb = new StringBuilder();
        preOrderRec(root, sb);
        return sb.toString();
    }

    private void preOrderRec(Node root, StringBuilder sb) {
        if (root != null) {
            sb.append(root.value).append(" ");
            preOrderRec(root.left, sb);
            preOrderRec(root.right, sb);
        }
    }

    // Recorrido PostOrden
    public String postOrder() {
        StringBuilder sb = new StringBuilder();
        postOrderRec(root, sb);
        return sb.toString();
    }

    private void postOrderRec(Node root, StringBuilder sb) {
        if (root != null) {
            postOrderRec(root.left, sb);
            postOrderRec(root.right, sb);
            sb.append(root.value).append(" ");
        }
    }

    // Verificar si el árbol está vacío
    public boolean isEmpty() {
        return root == null;
    }
}