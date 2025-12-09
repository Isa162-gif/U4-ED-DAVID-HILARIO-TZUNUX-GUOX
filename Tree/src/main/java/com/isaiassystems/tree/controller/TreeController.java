package com.amilcarsystems.tree.controller;

import com.amilcarsystems.tree.entity.BinaryTree;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class TreeController {

    @FXML
    private TextField inputValue;

    @FXML
    private Button insertButton;

    @FXML
    private Canvas canvas;

    @FXML
    private Label statusLabel;

    private final BinaryTree tree = new BinaryTree();

    @FXML
    public void initialize() {
        insertButton.setOnAction(e -> insertValue());
    }

    private void insertValue() {
        try {
            int value = Integer.parseInt(inputValue.getText());
            tree.insert(value);
            inputValue.clear();
            statusLabel.setText("Inserted: " + value);
            drawTree();
        } catch (NumberFormatException e) {
            statusLabel.setText("Enter a valid number!");
        }
    }

    private void drawTree() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        if (!tree.isEmpty()) {
            drawNode(gc, tree.getRoot(), canvas.getWidth() / 2, 40, canvas.getWidth() / 4);
        }
    }

    private void drawNode(GraphicsContext gc, BinaryTree.Node node, double x, double y, double offset) {
        if (node == null) return;

        // Dibuja nodo
        gc.setFill(Color.LIGHTBLUE);
        gc.fillOval(x - 15, y - 15, 30, 30);
        gc.setStroke(Color.DARKBLUE);
        gc.strokeOval(x - 15, y - 15, 30, 30);

        gc.setFill(Color.BLACK);
        gc.setFont(new Font(14));
        gc.fillText(String.valueOf(node.value), x - 5, y + 5);

        // Dibuja las ramas
        if (node.left != null) {
            gc.setStroke(Color.GRAY);
            gc.strokeLine(x, y + 15, x - offset, y + 60 - 15);
            drawNode(gc, node.left, x - offset, y + 60, offset / 2);
        }

        if (node.right != null) {
            gc.setStroke(Color.GRAY);
            gc.strokeLine(x, y + 15, x + offset, y + 60 - 15);
            drawNode(gc, node.right, x + offset, y + 60, offset / 2);
        }
    }
}