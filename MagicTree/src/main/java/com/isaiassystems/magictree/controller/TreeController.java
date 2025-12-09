package com.amilcarsystems.magictree.controller;

import com.amilcarsystems.magictree.entity.BinaryTree;
import com.amilcarsystems.magictree.entity.TreeNode;
import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;


import java.util.List;
import java.util.Random;

public class TreeController {

    @FXML private Canvas canvas;
    @FXML private TextField inputValue;
    @FXML private Button growButton, resetButton;
    @FXML private Button btnInOrder, btnPreOrder, btnPostOrder;
    @FXML private TextArea traversalOutput;

    private final DoubleProperty growthFactor = new SimpleDoubleProperty(0);
    private final BinaryTree binaryTree = new BinaryTree();
    private final Random random = new Random();
    private Timeline timeline;

    @FXML
    public void initialize() {
        growthFactor.addListener((obs, oldVal, newVal) -> drawTree(newVal.doubleValue()));
        drawTree(0);
    }

    @FXML
    public void onGrow() {
        if (timeline != null && timeline.getStatus() == Timeline.Status.RUNNING) return;

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(0), new KeyValue(growthFactor, 0)),
                new KeyFrame(Duration.seconds(3), new KeyValue(growthFactor, 1))
        );
        timeline.play();
    }

    @FXML
    public void onReset() {
        if (timeline != null) timeline.stop();
        growthFactor.set(0);
        drawTree(0);
        traversalOutput.clear();
    }

    @FXML
    public void onAddNode() {
        String value = inputValue.getText().trim();
        if (value.isEmpty() || growthFactor.get() < 1) return;

        binaryTree.insert(value);
        inputValue.clear();
        drawTree(1);
    }

    @FXML
    public void onInOrder() { highlightTraversal(binaryTree.inorder()); }
    @FXML
    public void onPreOrder() { highlightTraversal(binaryTree.preorder()); }
    @FXML
    public void onPostOrder() { highlightTraversal(binaryTree.postorder()); }

    private void highlightTraversal(List<TreeNode> nodes) {
        traversalOutput.setText("");
        new Thread(() -> {
            try {
                GraphicsContext gc = canvas.getGraphicsContext2D();
                for (TreeNode node : nodes) {
                    Thread.sleep(500);
                    javafx.application.Platform.runLater(() -> {
                        drawTree(1);
                        gc.setFill(Color.YELLOW);
                        gc.fillOval(node.x - 15, node.y - 15, 30, 30);
                        gc.setStroke(Color.BLACK);
                        gc.strokeText(node.value, node.x - 7, node.y + 5);
                        traversalOutput.appendText(node.value + " ");
                    });
                }
            } catch (InterruptedException ignored) {}
        }).start();
    }

    private void drawTree(double t) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.rgb(230, 255, 240));
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // árbol visual tupido
        drawBranch(gc, canvas.getWidth() / 2, canvas.getHeight(), -90, 120 * t, 8);

        // dibuja hojas con datos
        drawBinaryNodes(gc, binaryTree.getRoot());
    }

    private void drawBranch(GraphicsContext gc, double x1, double y1, double angle, double length, int depth) {
        if (depth == 0 || length < 5) return;
        double rad = Math.toRadians(angle);
        double x2 = x1 + Math.cos(rad) * length;
        double y2 = y1 + Math.sin(rad) * length;

        gc.setStroke(Color.rgb(60 + depth*10, 40 + depth*5, 20));
        gc.setLineWidth(depth / 1.2);
        gc.strokeLine(x1, y1, x2, y2);

        // dibuja hojas aleatorias en ramas
        if (depth < 3) {
            gc.setFill(Color.GREEN);
            gc.fillOval(x2 - 6, y2 - 6, 12, 12);
        }

        drawBranch(gc, x2, y2, angle - 15 - random.nextInt(20), length * 0.7, depth - 1);
        drawBranch(gc, x2, y2, angle + 15 + random.nextInt(20), length * 0.7, depth - 1);
    }

    private void drawBinaryNodes(GraphicsContext gc, TreeNode node) {
        if (node == null) return;

        gc.setFill(Color.LIGHTGREEN);
        gc.fillOval(node.x - 15, node.y - 15, 30, 30);
        gc.setStroke(Color.BLACK);
        gc.strokeOval(node.x - 15, node.y - 15, 30, 30);
        gc.strokeText(node.value, node.x - 7, node.y + 5);

        if (node.left != null) gc.strokeLine(node.x, node.y, node.left.x, node.left.y);
        if (node.right != null) gc.strokeLine(node.x, node.y, node.right.x, node.right.y);

        drawBinaryNodes(gc, node.left);
        drawBinaryNodes(gc, node.right);
    }
}
