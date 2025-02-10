package com.mycompany.javafxapplication1;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SecondaryController {
    
    @FXML
    private TextField userTextField;
    
    @FXML
    private TableView dataTableView;

    @FXML
    private Button secondaryButton;
    
    @FXML
    private Button refreshBtn;
    
    @FXML
    private Button logoutBtn;

    @FXML
    private Button deleteAccountBtn;
        
    @FXML
    private Button updateAccountBtn;
    
    @FXML
    private TextField customTextField;
   
    @FXML
    private  String sessionToken;
    
    @FXML
    private TableView<FileData> fileTableView;
    
    @FXML
    private TableColumn<FileData, Integer> idColumn;

    @FXML
    private TableColumn<FileData, String> fileNameColumn;

    @FXML
    private TableColumn<FileData, String> creationDateColumn;
 
    @FXML
    private Button viewFilesButton;

    @FXML
    private Button fileOperationsButton;

    
    
          public void setSessionToken(String sessionToken) {
          this.sessionToken = sessionToken;
          System.out.println("Session Token set: " + sessionToken);
    }
          public String getSessionToken() {
    return this.sessionToken;
    }
          
          public void initialise(String[] credentials) {
        userTextField.setText(credentials[0]);
        DB myObj = new DB();
        ObservableList<User> data;
        try {
            data = myObj.getDataFromTable();
            TableColumn user = new TableColumn("User");
        user.setCellValueFactory(
        new PropertyValueFactory<>("user"));

        TableColumn pass = new TableColumn("Pass");
        pass.setCellValueFactory(
            new PropertyValueFactory<>("pass"));
        dataTableView.setItems(data);
        dataTableView.getColumns().addAll(user, pass);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SecondaryController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
           private void openFileContentPage(FileData fileData) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("fileContent.fxml"));
            Parent root = loader.load();

            FileContentController controller = loader.getController();
            controller.setFileData(fileData);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(fileData.getFileName());
            stage.show();
        } catch (IOException e) {
            showAlert("Error", "Failed to load the file content page.");
            e.printStackTrace();
        }
    }
    
    @FXML
    private void RefreshBtnHandler(ActionEvent event){
        Stage primaryStage = (Stage) customTextField.getScene().getWindow();
        customTextField.setText((String)primaryStage.getUserData());
    }
        
    @FXML
    private void switchToPrimary(){
        Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) logoutBtn.getScene().getWindow();  
        try {
            
        
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("primary.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 640, 480);
            secondaryStage.setScene(scene);
            secondaryStage.setTitle("Login");
            secondaryStage.show();
            primaryStage.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void initializeFileTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        fileNameColumn.setCellValueFactory(new PropertyValueFactory<>("fileName"));
        creationDateColumn.setCellValueFactory(new PropertyValueFactory<>("creationDate"));

        fileTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                openFileContentPage(newSelection);
            }
        });
    }
    
    @FXML
    private void refreshFileTable() {
        DB db = new DB();
        int userId = getCurrentUserId(); // Retrieve the current user ID
        ObservableList<FileData> files = db.getFilesFromDB(userId); // Pass userId
        fileTableView.setItems(files);
    }
    private int getCurrentUserId() {
        return 1; 
    }
    
    
    
    @FXML
    private void logoutBtnHandler(){
    if (sessionToken != null) {
        DB db = new DB();
        db.logOutUserFunctionality(sessionToken);  // Invalidate the session token in DB
        sessionToken = null;  // Clear the local session token

        // Redirect to login screen
        Stage secondaryStage = new Stage();
        Stage primaryStage = (Stage) logoutBtn.getScene().getWindow();

        try {
            switchToPrimary();
        } catch (Exception e) {
            e.printStackTrace();
        }  
     }
    }
    
    @FXML
    private void deleteAccountBtnHandler() {
    if (sessionToken != null) {
        // Show a confirmation dialog before deleting
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Account Deletion");
        alert.setHeaderText("Are you sure you want to delete your account?");
        alert.setContentText("This action is permanent and cannot be undone.");

        // Show the alert and wait for user response
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            DB db = new DB();
            db.deleteAccount(sessionToken);  // Delete the account
            sessionToken = null;  // Clear local session token

            // Redirect to login screen
            if (deleteAccountBtn != null && deleteAccountBtn.getScene() != null) {
                Stage primaryStage = (Stage) deleteAccountBtn.getScene().getWindow();

                try {
                    FXMLLoader loader = new FXMLLoader();
                    loader.setLocation(getClass().getResource("primary.fxml"));
                    Parent root = loader.load();

                    Stage secondaryStage = new Stage();
                    Scene scene = new Scene(root, 640, 480);
                    secondaryStage.setScene(scene);
                    secondaryStage.setTitle("Login");
                    secondaryStage.show();

                    primaryStage.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.err.println("Error: deleteAccountBtn is null or has no scene.");
            }
        } else {
            // User clicked "No" or closed the dialog
            System.out.println("User cancelled account deletion.");
        }
    }
}
    
    @FXML
private void updateUserAccountBtnHandler() {
  try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("updateAccount.fxml"));
      Parent root = loader.load();

      UpdateUserAccountController controller = loader.getController();
      controller.setSessionToken(sessionToken); // Pass session token

      Stage stage = new Stage();
      stage.setTitle("Update Account");
      stage.setScene(new Scene(root, 400, 300));
      stage.show();
  } catch (Exception e) {
      e.printStackTrace();
  }
}
}
