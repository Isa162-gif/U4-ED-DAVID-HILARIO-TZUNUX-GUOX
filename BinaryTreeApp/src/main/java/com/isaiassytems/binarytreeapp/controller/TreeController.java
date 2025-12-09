package com.isaiassytems.binarytreeapp.controller;

import com.isaiassytems.binarytreeapp.entity.TreeNode;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class TreeController {

    @FXML
    private TextField inputField;
    @FXML
    private Button insertButton;
    @FXML
    private Button searchButton;
    @FXML
    private Button showButton;
    @FXML
    private TextArea resultArea;

    private TreeNode root; // raíz del árbol

    @FXML
    public void initialize() {
        resultArea.setEditable(false);
    }

    @FXML
    private void onInsert() {
        try {
            int value = Integer.parseInt(inputField.getText());
            if (root == null) {
                root = new TreeNode(value);
            } else {
                root.insert(value);
            }
            resultArea.setText("Insertado: " + value);
            inputField.clear();
        } catch (NumberFormatException e) {
            showAlert("Error", "Por favor, ingrese un número válido.");
        }
    }

    @FXML
    private void onSearch() {
        try {
            int value = Integer.parseInt(inputField.getText());
            if (root == null) {
                resultArea.setText("El árbol está vacío.");
            } else if (root.search(value)) {
                resultArea.setText("El valor " + value + " SÍ se encuentra en el árbol.");
            } else {
                resultArea.setText("El valor " + value + " NO está en el árbol.");
            }
            inputField.clear();
        } catch (NumberFormatException e) {
            showAlert("Error", "Por favor, ingrese un número válido.");
        }
    }

    @FXML
    private void onShow() {
        if (root == null) {
            resultArea.setText("El árbol está vacío.");
        } else {
            resultArea.setText("Recorrido In-Order:\n" + root.inOrder());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}