package com.mycompany.javafxapplication1;

import java.io.IOException;
import java.util.Optional;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
public class PrimaryController {

    @FXML
    private Button registerBtn;

    @FXML
    private TextField userTextField;

    @FXML
    private PasswordField passPasswordField;

    @FXML
    private void registerBtnHandler(ActionEvent event) {
        Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) registerBtn.getScene().getWindow();
        DB myObj = new DB();
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("register.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 640, 480);
            secondaryStage.setScene(scene);
            secondaryStage.setTitle("Register a new User");
            secondaryStage.show();
            primaryStage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void dialogue(String headerMsg, String contentMsg) {
        Stage secondaryStage = new Stage();
        Group root = new Group();
        Scene scene = new Scene(root, 300, 300, Color.DARKGRAY);

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText(headerMsg);
        alert.setContentText(contentMsg);

        Optional<ButtonType> result = alert.showAndWait();
    }
    
@FXML
    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    @FXML
private void SigninBtnHandler(ActionEvent event){
        String username = userTextField.getText().trim();
        String password = passPasswordField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Please enter both username and password.");
            return;
        }

        DB db = new DB();
    
        try {
            String sessionToken = db.validateUser(username, password); // Now returns a session token

            if (sessionToken != null) {
                // Store session token (e.g., in memory, file, or session manager)
                System.out.println("Login Successful. Session Token: " + sessionToken);

                // Redirect to the secondary scene
                switchToSecondary(sessionToken);
            } else {
                dialogue("Invalid Username / Password", "Please try again!");
            }
        } catch (Exception e) {
            showAlert("Database Error", "Could not validate user: " + e.getMessage());
            e.printStackTrace();
        }
    }
 @FXML
    private void switchToSecondary(String sessionToken) {
        Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) registerBtn.getScene().getWindow();
        try {
            DB db = new DB();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("secondary.fxml"));
            Parent root = loader.load();

            // ✅ Get the correct controller instance
            SecondaryController controller = loader.getController();

            if (controller != null) {
                controller.setSessionToken(sessionToken);
            } else {
                System.out.println("❌ Error: SecondaryController instance is null!");
            }

            Scene scene = new Scene(root, 1000, 500);
            secondaryStage.setScene(scene);
            secondaryStage.setTitle("User Dashboard");
            secondaryStage.show();
            primaryStage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }


