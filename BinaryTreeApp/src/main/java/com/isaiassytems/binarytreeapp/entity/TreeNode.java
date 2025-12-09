package com.isaiassytems.binarytreeapp.entity;

public class TreeNode {
    int value;
    TreeNode left;
    TreeNode right;

    public TreeNode(int value) {
        this.value = value;
        left = null;
        right = null;
    }

    // Método para insertar un nuevo valor en el árbol
    public void insert(int newValue) {
        if (newValue < this.value) {
            if (left == null)
                left = new TreeNode(newValue);
            else
                left.insert(newValue);
        } else if (newValue > this.value) {
            if (right == null)
                right = new TreeNode(newValue);
            else
                right.insert(newValue);
        }
    }

    // Método para buscar un valor en el árbol
    public boolean search(int target) {
        if (target == this.value)
            return true;
        else if (target < this.value && left != null)
            return left.search(target);
        else if (target > this.value && right != null)
            return right.search(target);
        return false;
    }

    // Recorrido in-order
    public String inOrder() {
        StringBuilder sb = new StringBuilder();
        if (left != null)
            sb.append(left.inOrder()).append(" ");
        sb.append(value);
        if (right != null)
            sb.append(" ").append(right.inOrder());
        return sb.toString();
    }
}
