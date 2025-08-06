package com.mycompany.javafxapplication1;

import com.mycompany.javafxapplication1.SecondaryController.ComboBox;
import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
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
import javafx.scene.control.TableRow;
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
    private TableView<FileOperation> fileTableView;
    
    @FXML
    private TableColumn<FileOperation, Integer> idColumn;

    @FXML
    private TableColumn<FileOperation, String> fileNameColumn;

    @FXML
    private TableColumn<FileOperation, String> creationDateColumn;
 
    @FXML
    private Button viewFilesButton;

    @FXML
    private Button fileOperationsButton;
    
    @FXML
    private TableView<File> documentTableView; 

@FXML
private TableColumn<File, String> documentNameColumn;

@FXML
private TableColumn<File, String> documentOwnerColumn;

@FXML
private TableColumn<File, String> CreationDateColumn;

@FXML
private TableColumn<File, String> modificationDateColumn;

@FXML
private ComboBox<String> userSelectionBox;

@FXML
private ComboBox<String> permissionSelectionBox;

@FXML
private Button shareDocumentBtn;
    private Object filesTableView;
    private final DB db = new DB();
    
          public void setSessionToken(String sessionToken) {
          this.sessionToken = sessionToken;
          System.out.println("Session Token set: " + sessionToken);
    }
          public String getSessionToken() {
    return this.sessionToken;
    }
          
          private void loadFilesTable() {
    documentNameColumn.setCellValueFactory(new PropertyValueFactory<>("doc_name"));
    documentOwnerColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
    
    // making the date readable
    CreationDateColumn.setCellValueFactory(cellData -> {
    Timestamp createdDate = cellData.getValue().getCreatedDate();
    return new SimpleStringProperty(formatValue(createdDate));
    });
    
    // making the date readable
    modificationDateColumn.setCellValueFactory(cellData -> {
    Timestamp updatedDate = cellData.getValue().getUpdatedDate();
    return new SimpleStringProperty(formatValue(updatedDate));
     });

    // Fetch files for the logged-in user
    documentTableView.setItems(db.getUserDocuments(getLoggedInUsername()));

    // Make rows selectable
    documentTableView.setRowFactory(tv -> {
        TableRow<FileOperation> row = new TableRow<>();
        row.setOnMouseClicked(event -> {
            if (!row.isEmpty() && event.getClickCount() == 2) { // Double-click
                FileOperation selectedFile = row.getItem();
                loadFileEditor(selectedFile);
            }
        });
        return row;
    });
}
          
          private String fetchLoggedInUsername() {
    User user = DB.getAccountDetails(sessionToken);
    return user != null ? user.getUsername() : "";
}
          
          private String formatValue(Timestamp timestamp) {
    if (timestamp == null) return "N/A";
    SimpleDateFormat formatter = new SimpleDateFormat("MMMM d, yyyy hh:mm a", Locale.ENGLISH);
    return formatter.format(timestamp);
}
          
          private void loadFileEditor(FileOperation file) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("editFile.fxml"));
        Parent root = loader.load();

        // Get the controller and pass necessary data
        FileUpdateController controller = loader.getController();
        controller.setSessionTokenAndFile(sessionToken, file);

        Stage stage = new Stage();
        stage.setTitle("File Editor - " + file.getDocName());
        stage.setScene(new Scene(root));
        stage.show();
    } catch (Exception e) {
        e.printStackTrace();
        showAlert("Error", "Failed to open file editor.");
    }
}
          
          private void retrieveUsers() {
    ObservableList<String> users = db.retrieveAllUsernamesExceptCurrent(sessionToken);
    if (users != null && !users.isEmpty()) {
        userSelectionBox.setItems(users);
        userSelectionBox.getSelectionModel().selectFirst(); // Auto-select first user
    } else {
        userSelectionBox.setDisable(true);
        userSelectionBox.setPromptText("No Users Available");
    }
}
          
@FXML
private void ShareFileToUser() {
    File selectedFile = filesTableView.getSelectedItem();
    String selectedUser = userSelectionBox.getValue();
    String selectedPermission = permissionSelectionBox.getValue();

    if (selectedFile == null || selectedUser == null || selectedPermission == null) {
        showAlert("Warning", "Please select a file, a user, and a permission level.");
        return;
    }


    boolean success = db.grantFilePermission(selectedFile.getFileId(), selectedUser, selectedFile.getUsername(), selectedPermission);
    if (success) {
        showAlert("Success", "File shared successfully with " + selectedUser);
    } else {
        showAlert("Error", "Failed to share file.");
    }
}

@FXML
public void initialize() {
    // Populate the permission dropdown
    permissionSelectionBox.setItems(FXCollections.observableArrayList("Read", "Write", "Delete", "Full Access"));

    // Load users (excluding the current user)
    retrieveUsers();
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

@FXML
private void createFileOperation() {
    // Add create new file logic here
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("createFile.fxml"));
        Parent root = loader.load();

        FileOperationController controller = loader.getController();
        controller.setSessionToken(sessionToken);

        Stage stage = new Stage();
        stage.setTitle("Create file");
        stage.setScene(new Scene(root, 600, 500));
        stage.show();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    private void showAlert(String success, String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static class ComboBox {

        public ComboBox() {
        }
    }

}
