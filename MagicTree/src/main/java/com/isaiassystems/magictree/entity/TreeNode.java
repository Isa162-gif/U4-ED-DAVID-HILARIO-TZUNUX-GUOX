package com.amilcarsystems.magictree.entity;

public class TreeNode {
    public String value; // puede ser número o palabra
    public TreeNode left;
    public TreeNode right;
    public double x, y; // posición en pantalla

    public TreeNode(String value) {
        this.value = value;
    }
}