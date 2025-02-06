/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;


/**
 *
 * @author ntu-user
 */
// needed imports
import javafx.beans.property.SimpleStringProperty;


public class User {
    private SimpleStringProperty username;
    private SimpleStringProperty password;
    private String sessionToken;

    
    public User(String username, String password, String sessionToken1) {
    this.username = new SimpleStringProperty(username);
    this.password = new SimpleStringProperty(password);
}

    User(String username) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getters
    public String getUsername() { return username.get(); }
    public String getPassword() { return password.get() ; }
    public String getSessionToken() { return sessionToken; }
    
    // Setters
    public void setUsername(String username) { this.username.set(username); }
    public void setPassword(String password) { this.username.set(password); }
    public void setSessionToken(String sessionToken) { this.sessionToken = sessionToken; }
}