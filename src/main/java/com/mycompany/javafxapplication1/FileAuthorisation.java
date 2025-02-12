/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

/**
 *
 * @author ntu-user
 */
public class FileAuthorisation {
    private String permissionId;
    private String documentId;
    private String username;
    private String documentOwner;
    private String accessLevel;

    public FileAuthorisation(String permissionId, String documentId, String username, String documentOwner, String accessLevel) {
        this.permissionId = permissionId;
        this.documentId = documentId;
        this.username = username;
        this.documentOwner = documentOwner;
        this.accessLevel = accessLevel;
    }

    // Getters and Setters
    public String getPermissionId() { return permissionId; }
    public void setPermissionId(String permissionId) { this.permissionId = permissionId; }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getDocumentOwner() { return documentOwner; }
    public void setDocumentOwner(String documentOwner) { this.documentOwner = documentOwner; }

    public String getAccessLevel() { return accessLevel; }
    public void setAccessLevel(String accessLevel) { this.accessLevel = accessLevel; }
}