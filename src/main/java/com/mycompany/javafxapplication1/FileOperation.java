 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.sql.Timestamp;

/**
 *
 * @author ntu-user
 */
public class FileOperation {
    private String docId;
    private String docUser;
    private String docName;
    private String docPath;   // added a new attribute 
    private byte[] docContent;    // change the datatype from string to byte[]
    private Timestamp docCreationDate;
    private Timestamp docModificationDate;

    public FileOperation(String docId, String docUser, String docName, String docPath, byte[] docContent, Timestamp docCreationDate, Timestamp docModificationDate) {
        this.docId = docId;
        this.docUser = docUser;
        this.docName = docName;
        this.docPath = docPath;
        this.docContent = docContent;
        this.docCreationDate = docCreationDate;
        this.docModificationDate = docModificationDate;
    }

    // Getters and Setters
    public String getDocId() { return docId; }
    public void setDocId(String docId) { this.docId = docId; }

    public String getDocUser() { return docUser; }
    public void setDocUser(String docUser) { this.docUser = docUser; }

    public String getDocName() { return docName; }
    public void setDocName(String docName) { this.docName = docName; }
    
    // added a getter and setter function
    public String getDocPath() { return docPath; }
    public void setFilePath(String filePath) { this.docPath = filePath; }
    
    // changed the datatype to byte[]
    public byte[] getDocContent() { return docContent; }
    public void setDocContent(byte[] docContent) { this.docContent = docContent; }

    public Timestamp getDocCreationDate() { return docCreationDate; }
    public void setDocCreationDate(Timestamp docCreationDate) { this.docCreationDate = docCreationDate; }

    public Timestamp getDocModificationDate() { return docModificationDate; }
    public void setDocModificationDate(Timestamp docModificationDate) { this.docModificationDate = docModificationDate; }

    Timestamp getCreatedDate() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    Timestamp getUpdatedDate() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getFileId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getFileId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getFileId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
