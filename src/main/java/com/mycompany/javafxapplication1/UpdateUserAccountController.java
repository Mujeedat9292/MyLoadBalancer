/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.security.spec.InvalidKeySpecException;


/**
 *
 * @author ntu-user
 */
public class UpdateAccountController {
    private String sessionToken;
    private DB db = new DB();

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button updateButton;

    @FXML
    private Button cancelButton;

    // Method to set session token and populate fields
    public void setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;

        // Fetch user details and populate fields
        User user = db.getAccountDetails(sessionToken);
        if (user != null) {
            usernameField.setText(user.getUsername());
        }
    }

    @FXML
    private void updateUserAccount() {
        String newUsername = usernameField.getText();
        String newPassword = passwordField.getText();

        if (newUsername.isEmpty()) {
            showAlert("Error", "Please fill in all fields (Password can be left blank).");
            return;
        }

        try {
            // Check if username already exists before updating
            if (db.doesUsernameExists(newUsername, sessionToken)) {
                showAlert("Error", "Username already exists! Please choose a different one.");
                return;
            }

            db.updateUserDetails(sessionToken, newUsername, newPassword);
            showAlert("Success", "Account updated successfully.");
            closeWindow();
        } catch (InvalidKeySpecException e) {
            e.printStackTrace();
            showAlert("Error", "An error occurred while updating the account.");
        }
    }

    @FXML
    private void cancelUpdate() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) updateButton.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
}