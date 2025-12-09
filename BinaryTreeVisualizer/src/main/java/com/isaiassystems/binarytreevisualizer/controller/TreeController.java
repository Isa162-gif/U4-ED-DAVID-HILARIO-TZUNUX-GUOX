package com.amilcarsystems.binarytreevisualizer.controller;

import com.amilcarsystems.binarytreevisualizer.entity.BinaryTree;
import com.amilcarsystems.binarytreevisualizer.entity.TreeNode;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;


public class TreeController {
    @FXML private TextField inputValue;
    @FXML private Canvas treeCanvas;

    private final BinaryTree binaryTree = new BinaryTree();

    @FXML
    public void initialize() {
        drawTree(); // inicia vacío
    }

    @FXML
    public void onAddNode() {
        try {
            int value = Integer.parseInt(inputValue.getText());
            binaryTree.insert(value);
            drawTree();
            inputValue.clear();
        } catch (NumberFormatException e) {
            inputValue.setText("Only numbers!");
        }
    }

    private void drawTree() {
        GraphicsContext gc = treeCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, treeCanvas.getWidth(), treeCanvas.getHeight());
        drawNode(gc, binaryTree.getRoot(), treeCanvas.getWidth() / 2, 50, 100);
    }

    private void drawNode(GraphicsContext gc, TreeNode node, double x, double y, double offset) {
        if (node == null) return;

        gc.setFill(Color.LIGHTBLUE);
        gc.fillOval(x - 15, y - 15, 30, 30);
        gc.setStroke(Color.BLACK);
        gc.strokeText(String.valueOf(node.value), x - 5, y + 5);

        if (node.left != null) {
            gc.strokeLine(x, y, x - offset, y + 80);
            drawNode(gc, node.left, x - offset, y + 80, offset / 1.5);
        }

        if (node.right != null) {
            gc.strokeLine(x, y, x + offset, y + 80);
            drawNode(gc, node.right, x + offset, y + 80, offset / 1.5);
        }
    }
}
