package com.amilcarsystems.magictree.entity;

import java.util.ArrayList;
import java.util.List;

public class BinaryTree {
    private TreeNode root;

    public void insert(String value) {
        root = insertRec(root, value, 0, 0);
    }

    private TreeNode insertRec(TreeNode node, String value, double x, double y) {
        if (node == null) {
            TreeNode newNode = new TreeNode(value);
            newNode.x = x;
            newNode.y = y;
            return newNode;
        }
        if (value.compareTo(node.value) < 0)
            node.left = insertRec(node.left, value, node.x - 80, node.y + 100);
        else if (value.compareTo(node.value) > 0)
            node.right = insertRec(node.right, value, node.x + 80, node.y + 100);
        return node;
    }

    public TreeNode getRoot() {
        return root;
    }

    public List<TreeNode> inorder() {
        List<TreeNode> result = new ArrayList<>();
        inorderRec(root, result);
        return result;
    }

    private void inorderRec(TreeNode node, List<TreeNode> result) {
        if (node != null) {
            inorderRec(node.left, result);
            result.add(node);
            inorderRec(node.right, result);
        }
    }

    public List<TreeNode> preorder() {
        List<TreeNode> result = new ArrayList<>();
        preorderRec(root, result);
        return result;
    }

    private void preorderRec(TreeNode node, List<TreeNode> result) {
        if (node != null) {
            result.add(node);
            preorderRec(node.left, result);
            preorderRec(node.right, result);
        }
    }

    public List<TreeNode> postorder() {
        List<TreeNode> result = new ArrayList<>();
        postorderRec(root, result);
        return result;
    }

    private void postorderRec(TreeNode node, List<TreeNode> result) {
        if (node != null) {
            postorderRec(node.left, result);
            postorderRec(node.right, result);
            result.add(node);
        }
    }
}
