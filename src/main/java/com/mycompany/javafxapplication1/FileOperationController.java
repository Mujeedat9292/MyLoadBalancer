/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.UUID;

//added imports
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.mycompany.javafxapplication1.User;

/**
 *
 * @author ntu-user
 */
public class FileOperationController {
    private String userSessionToken;
    
    @FXML 
    private TextField documentNameInput;
    
    @FXML 
    private TextArea documentContentInput;
    private String docName;
    private byte[] docContent;
    
    // Method to set session token when switching controllers
    public void setSessionToken(String userSessionToken) {
        this.userSessionToken = userSessionToken;
    }
    
    @FXML
    private void createDocument() {
        String documentName = documentNameInput.getText().trim();
        String documentContent = documentContentInput.getText().trim();
        String username = fetchCurrentUsername(); // Fetch the current user's username

        if (documentName.isEmpty() || documentContent.isEmpty()) {
            displayAlert("Error", "Please enter both a document name and content.");
            return;
        }

        try {
            // Ensure directory exists
            java.io.File directory = new java.io.File("files/");
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Create a temporary file to store the content
            java.io.File tempFile = new java.io.File("files/" + docName + ".txt");
            FileWriter writer = new FileWriter(tempFile);
            writer.write(docContent);
            writer.close();

            // Define ZIP parameters
            ZipParameters zipParameters = new ZipParameters();
            zipParameters.setCompressionLevel(CompressionLevel.NORMAL);
            zipParameters.setEncryptFiles(true);
            zipParameters.setEncryptionMethod(EncryptionMethod.AES);

            // Create ZIP file with encryption
            String zipFilePath = "files/" + docName + ".zip";
            ZipFile zipFile = new ZipFile(zipFilePath, ZIP_PASSWORD.toCharArray());
            zipFile.addFile(tempFile, zipParameters);

            // Delete the temporary text file after zipping
            tempFile.delete();

            // Read the ZIP file content into a byte array
            byte[] zipContent = Files.readAllBytes(Paths.get(zipFilePath));

            // Save file path & content in the database
            DB database = new DB();
            String documentId = UUID.randomUUID().toString();
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());

            FileOperation newDocument = new FileOperation(documentId, username, documentName + ".zip", zipFilePath, zipContent, timestamp, timestamp);
            database.addDocumentDataToDB(newDocument);

            showAlert("Success", "File saved and encrypted successfully: " + docName + ".zip");
        } catch (Exception e) {
            showAlert("Error", "Error creating and encrypting file.");
            e.printStackTrace();
        }
    }

    private String fetchCurrentUsername() {
        DB database = new DB();
        User user = database.AccountDetails(userSessionToken);
        if (user != null) {
            return user.getUsername();
        }
        return "unknown_user"; // Fallback if the user isn't found
    }

    private void displayAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void clearInputFields() {
        documentNameInput.clear();
        documentContentInput.clear();
    }

    private void showAlert(String success, String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setSessionTokenAndFile(String sessionToken, FileOperation file) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class ZIP_PASSWORD {

        private static char[] toCharArray() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        public ZIP_PASSWORD() {
        }
    }

}