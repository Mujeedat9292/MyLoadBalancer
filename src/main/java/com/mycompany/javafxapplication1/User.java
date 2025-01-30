/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author ntu-user
 */
// needed imports
import javafx.beans.property.SimpleStringProperty;


public class User {
    private SimpleStringProperty username;
    private SimpleStringProperty password;

    public User(String username, String password) {
        this.username = new SimpleStringProperty(username);
        this.password = new SimpleStringProperty(password);
    }

    // Getters
    public String getUsername() { return username.get(); }
    public String getPassword() { return password.get() ; }
    
    // Setters
    public void setUsername(String username) { this.username.set(username); }
    public void setPassword(String password) { this.username.set(password); }
}