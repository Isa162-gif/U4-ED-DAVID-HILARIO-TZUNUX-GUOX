package com.amilcarsystems.colortree.controller;

import com.amilcarsystems.colortree.entity.BinaryTree;
import com.amilcarsystems.colortree.entity.TreeNode;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.List;
import java.util.Random;

public class TreeController {
    @FXML private TextField inputValue;
    @FXML private Canvas treeCanvas;
    @FXML private TextArea traversalOutput;
    @FXML private Button btnInOrder;
    @FXML private Button btnPreOrder;
    @FXML private Button btnPostOrder;

    private final BinaryTree binaryTree = new BinaryTree();
    private final Random random = new Random();

    @FXML
    public void onAddNode() {
        try {
            int value = Integer.parseInt(inputValue.getText());
            binaryTree.insert(value);
            inputValue.clear();
            drawTreeWithAnimation();
        } catch (NumberFormatException e) {
            inputValue.setText("Only numbers!");
        }
    }

    @FXML
    public void onInOrder() {
        showTraversal("InOrder", binaryTree.inorder());
    }

    @FXML
    public void onPreOrder() {
        showTraversal("PreOrder", binaryTree.preorder());
    }

    @FXML
    public void onPostOrder() {
        showTraversal("PostOrder", binaryTree.postorder());
    }

    private void showTraversal(String type, List<Integer> list) {
        traversalOutput.setText(type + " traversal:\n" + list.toString());
        animateTraversal(list);
    }

    private void drawTreeWithAnimation() {
        GraphicsContext gc = treeCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, treeCanvas.getWidth(), treeCanvas.getHeight());
        drawNode(gc, binaryTree.getRoot(), treeCanvas.getWidth() / 2, 50, 120);
    }

    private void drawNode(GraphicsContext gc, TreeNode node, double x, double y, double offset) {
        if (node == null) return;

        Color color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        gc.setFill(color);
        gc.fillOval(x - 15, y - 15, 30, 30);
        gc.setStroke(Color.BLACK);
        gc.strokeOval(x - 15, y - 15, 30, 30);
        gc.strokeText(String.valueOf(node.value), x - 5, y + 5);

        FadeTransition ft = new FadeTransition(Duration.millis(500), treeCanvas);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();

        if (node.left != null) {
            gc.setStroke(Color.GRAY);
            gc.strokeLine(x, y, x - offset, y + 80);
            drawNode(gc, node.left, x - offset, y + 80, offset / 1.5);
        }

        if (node.right != null) {
            gc.setStroke(Color.GRAY);
            gc.strokeLine(x, y, x + offset, y + 80);
            drawNode(gc, node.right, x + offset, y + 80, offset / 1.5);
        }
    }

    private void animateTraversal(List<Integer> list) {
        GraphicsContext gc = treeCanvas.getGraphicsContext2D();
        new Thread(() -> {
            try {
                for (int val : list) {
                    Thread.sleep(600);
                    javafx.application.Platform.runLater(() -> {
                        gc.setFill(Color.YELLOW);
                        highlightNode(gc, binaryTree.getRoot(), val, treeCanvas.getWidth() / 2, 50, 120);
                    });
                }
            } catch (InterruptedException ignored) {}
        }).start();
    }

    private void highlightNode(GraphicsContext gc, TreeNode node, int val, double x, double y, double offset) {
        if (node == null) return;
        if (node.value == val) {
            gc.fillOval(x - 15, y - 15, 30, 30);
            gc.strokeText(String.valueOf(node.value), x - 5, y + 5);
        }
        if (node.left != null)
            highlightNode(gc, node.left, val, x - offset, y + 80, offset / 1.5);
        if (node.right != null)
            highlightNode(gc, node.right, val, x + offset, y + 80, offset / 1.5);
    }
}
