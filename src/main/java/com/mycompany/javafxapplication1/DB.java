/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.javafxapplication1;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.UUID;

/**
 *
 * @author ntu-user
 */
public class DB {
    // MySQL connection 
    private static final String DATABASE_NAME = "<mysql_databasename>";
    private static final String DATABASE_USER = "<username>";
    private static final String DATABASE_PASSWORD = "<password>";
    private static final String DATABASE_URL = "jdbc:mysql://lamp-server:3306/" + DATABASE_NAME + "?useSSL=false";
    
    private static Connection establishMySQLConnection() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASSWORD);
    }
    
    private String fileName = "jdbc:sqlite:./comp20081.db";
    private static Connection establishSQLiteConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:./comp20081.db");
    }

    private int timeout = 30;
    private String dataBaseName = "COMP20081";
    private String dataBaseTableName = "Users";
    Connection connection = null;
    private Random random = new SecureRandom();
    private String characters = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private int iterations = 10000;
    private int keylength = 256;
    private String saltValue;
    private String decryptContent(String encryptedContent) {
    byte[] decodedBytes = Base64.getDecoder().decode(encryptedContent);
    return new String(decodedBytes, StandardCharsets.UTF_8);
    }
    private int getCurrentUserId() {
    return 1; 
    }
    
    /**
     * @brief constructor - generates the salt if it doesn't exists or load it from the file .salt
     */
    DB() {
        try {
            File fp = new File(".salt");
            if (!fp.exists()) {
                saltValue = this.getSaltvalue(30);
                FileWriter myWriter = new FileWriter(fp);
                myWriter.write(saltValue);
                myWriter.close();
            } else {
                Scanner myReader = new Scanner(fp);
                while (myReader.hasNextLine()) {
                    saltValue = myReader.nextLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
            
    String sqlFiles = 
                    "CREATE TABLE IF NOT EXISTS Files ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "users_Id INTEGER, "  // Refers to the user who created the file
                + "files_Name TEXT NOT NULL, "  // Added NOT NULL
                + "files_Content TEXT NOT NULL, "
                + "creationDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "  // Added comma
                + "FOREIGN KEY (users_Id) REFERENCES Users(id)"
                + ");";
    statement.executeUpdate(sqlFiles);
    
    //function to generate a unique token for users session
    public String generateSessionToken() {
       return UUID.randomUUID().toString(); // Generates a unique session token
    }
    /**
     * @throws java.lang.ClassNotFoundException
     * @brief create a new table
     * @param tableName name of type String
     */
    public void createTable(String tableName) throws ClassNotFoundException {
        try {
            // create a database connection
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(fileName);
            String sql = "CREATE TABLE IF NOT EXISTS  " + this.dataBaseTableName + "("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "username TEXT UNIQUE NOT NULL,"
                + "password TEXT NOT NULL,"
                + "sessionToken TEXT)";

        try (Statement statement = connection.createStatement()) {
                statement.setQueryTimeout(timeout);
                statement.executeUpdate(sql);
            }

            System.out.println("Users table checked/created successfully.");


        } catch (SQLException ex) {
            Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

    /**
     * @brief delete table
     * @param tableName of type String
     */
    public void delTable(String tableName) throws ClassNotFoundException {
        try {
            // create a database connection
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(fileName);
            var statement = connection.createStatement();
            statement.setQueryTimeout(timeout);
            statement.executeUpdate("drop table if exists " + tableName);
        } catch (SQLException ex) {
            Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
    }

   
    /**
     * @param user
     * @throws java.security.spec.InvalidKeySpecException
     * @throws java.lang.ClassNotFoundException
     * @brief get data from the Database method
     * @retunr results as ResultSet
     */
public void addDataToDB(User user) throws InvalidKeySpecException, ClassNotFoundException {
String sql = "INSERT INTO Users (username, password,sessionToken) VALUES (?, ?, ?)";

        try (Connection mysqlConn = establishMySQLConnection(); Connection sqliteConn = establishSQLiteConnection()) {
            try (PreparedStatement pstmtMySQL = mysqlConn.prepareStatement(sql); PreparedStatement pstmtSQLite = sqliteConn.prepareStatement(sql)) {
                pstmtMySQL.setString(1, user.getUsername());
                pstmtMySQL.setString(2, generateSecurePassword(user.getPassword()));
                pstmtMySQL.setString(3, user.getSessionToken());
                pstmtMySQL.executeUpdate();

               
                pstmtSQLite.setString(1, user.getUsername());
                pstmtSQLite.setString(2, generateSecurePassword(user.getPassword()));
                pstmtSQLite.setString(3, user.getSessionToken());
                pstmtSQLite.executeUpdate();
            }
            System.out.println("User added successfully in both databases: " + user.getUsername());
        } catch (SQLException | InvalidKeySpecException e) {
            e.printStackTrace();
        }
    }
    
// function to create a session token
    private String createSessionToken(Connection conn, String username) throws SQLException {
        String sessionToken = UUID.randomUUID().toString();
        String updateSql = "UPDATE Users SET sessionToken = ? WHERE username = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
            pstmt.setString(1, sessionToken);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
        }
        return sessionToken;
    }
    

    public ObservableList<User> getDataFromTable() throws ClassNotFoundException {
        ObservableList<User> result = FXCollections.observableArrayList();
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection(fileName);
            var statement = connection.createStatement();
            statement.setQueryTimeout(timeout);
            ResultSet rs = statement.executeQuery("select * from " + this.dataBaseTableName);
            while (rs.next()) {
                // read the result set
                //result.add(new User(rs.getString("name"),rs.getString("password")));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                // connection close failed.
                System.err.println(e.getMessage());
            }
        }
        return result;
    }
public void logOutUserFunctionality(String sessionToken) {
        String sql = "UPDATE Users SET sessionToken = NULL WHERE sessionToken = ?";

        try (Connection mysqlConn = establishMySQLConnection(); Connection sqliteConn = establishSQLiteConnection()) {
            try (PreparedStatement pstmtMySQL = mysqlConn.prepareStatement(sql);
                 PreparedStatement pstmtSQLite = sqliteConn.prepareStatement(sql)) {

                pstmtMySQL.setString(1, sessionToken);
                pstmtMySQL.executeUpdate();

                pstmtSQLite.setString(1, sessionToken);
                pstmtSQLite.executeUpdate();
            }
            System.out.println("User logged out successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
     
    public String validateUser(String username, String password) throws InvalidKeySpecException, ClassNotFoundException {
        String sessionToken = null;
        String sql = "SELECT password FROM Users WHERE username = ?";
        
        try (Connection sqliteConn = establishSQLiteConnection()) {
            try (PreparedStatement pstmt = sqliteConn.prepareStatement(sql)) {
                pstmt.setString(1, username);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    String storedPassword = rs.getString("password");
                    if (storedPassword.equals(generateSecurePassword(password))) {
                        return createSessionToken(sqliteConn, username);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        try (Connection mysqlConn = establishMySQLConnection()) {
            try (PreparedStatement pstmt = mysqlConn.prepareStatement(sql)) {
                pstmt.setString(1, username);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    String storedPassword = rs.getString("password");
                    if (storedPassword.equals(generateSecurePassword(password))) {
                        return createSessionToken(mysqlConn, username);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    private String getSaltvalue(int length) {
        StringBuilder finalval = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            finalval.append(characters.charAt(random.nextInt(characters.length())));
        }

        return new String(finalval);
    }

    /* Method to generate the hash value */
    private byte[] hash(char[] password, byte[] salt) throws InvalidKeySpecException {
        PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, keylength);
        Arrays.fill(password, Character.MIN_VALUE);
        try {
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            return skf.generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new AssertionError("Error while hashing a password: " + e.getMessage(), e);
        } finally {
            spec.clearPassword();
        }
    }

    public String generateSecurePassword(String password) throws InvalidKeySpecException {
        String finalval = null;

        byte[] securePassword = hash(password.toCharArray(), saltValue.getBytes());

        finalval = Base64.getEncoder().encodeToString(securePassword);

        return finalval;
    }

    /**
     * @brief get table name
     * @return table name as String
     */
    public String getTableName() {
        return this.dataBaseTableName;
    }

    /**
     * @brief print a message on screen method
     * @param message of type String
     */
    public void log(String message) {
        System.out.println(message);

    }

// function to delete users account
    public void deleteAccount(String sessionToken) {
        String sql = "DELETE FROM Users WHERE sessionToken = ?";

        try (Connection mysqlConn = establishMySQLConnection(); Connection sqliteConn = establishSQLiteConnection()) {
            try (PreparedStatement pstmtMySQL = mysqlConn.prepareStatement(sql);
                 PreparedStatement pstmtSQLite = sqliteConn.prepareStatement(sql)) {

                pstmtMySQL.setString(1, sessionToken);
                pstmtMySQL.executeUpdate();

                pstmtSQLite.setString(1, sessionToken);
                pstmtSQLite.executeUpdate();
            }
            System.out.println("User account deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // function to get the users details

    /**
     *
     * @param sessionToken
     * @return
     */
public User AccountDetails(String sessionToken) {
    String sql = "SELECT username FROM Users WHERE sessionToken = ?";
    User user = null;

    try (Connection conn = establishMySQLConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, sessionToken);
        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            String username = rs.getString("username");

            user = new User(username);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return user;
}




// function to search the database if the same username exists or not
public boolean doesUsernameExists(String newUsername, String sessionToken) {
    String sql = "SELECT COUNT(*) FROM Users WHERE username = ? AND sessionToken <> ?";

    try (Connection mysqlConn = establishMySQLConnection(); 
         Connection sqliteConn = establishSQLiteConnection()) {

        // Check in MySQL
        try (PreparedStatement pstmtMySQL = mysqlConn.prepareStatement(sql)) {
            pstmtMySQL.setString(1, newUsername);
            pstmtMySQL.setString(2, sessionToken);
            ResultSet rsMySQL = pstmtMySQL.executeQuery();
            if (rsMySQL.next() && rsMySQL.getInt(1) > 0) {
                System.out.println("Username exists in MySQL.");
                return true;
            }
        }

        // Check in SQLite
        try (PreparedStatement pstmtSQLite = sqliteConn.prepareStatement(sql)) {
            pstmtSQLite.setString(1, newUsername);
            pstmtSQLite.setString(2, sessionToken);
            ResultSet rsSQLite = pstmtSQLite.executeQuery();
            if (rsSQLite.next() && rsSQLite.getInt(1) > 0) {
                System.out.println("Username exists in SQLite.");
                return true;
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}





// function to update the acount
public void updateAccountDetails(String sessionToken, String newUsername, String newPassword) throws InvalidKeySpecException {
    // Check if the username already exists in the database (excluding the current user)
    if (doesUsernameExists(newUsername, sessionToken)) {
        System.out.println("Username already exists. Please choose a different one.");
        return;
    }

    // Construct SQL query
    String sql = "UPDATE Users SET username = ?" +
                 (newPassword.isEmpty() ? "" : ", password = ?") + 
                 " WHERE sessionToken = ?";

    try (Connection mysqlConn = establishMySQLConnection(); Connection sqliteConn = establishSQLiteConnection()) {
        try (PreparedStatement pstmtMySQL = mysqlConn.prepareStatement(sql);
             PreparedStatement pstmtSQLite = sqliteConn.prepareStatement(sql)) {

                pstmtMySQL.setString(1, newUsername);
            if (!newPassword.isEmpty()) {
                pstmtMySQL.setString(2, generateSecurePassword(newPassword));
                pstmtMySQL.setString(4, sessionToken);
            } else {
                pstmtMySQL.setString(3, sessionToken);
            }
            int mysqlRows = pstmtMySQL.executeUpdate();


            pstmtSQLite.setString(1, newUsername);
            if (!newPassword.isEmpty()) {
                pstmtSQLite.setString(2, generateSecurePassword(newPassword));
                pstmtSQLite.setString(4, sessionToken);
            } else {
                pstmtSQLite.setString(3, sessionToken);
            }
            int sqliteRows = pstmtSQLite.executeUpdate();
            // Confirm if the update was successful
            if (mysqlRows > 0 || sqliteRows > 0) {
                System.out.println("User account updated successfully.");
            } else {
                System.out.println("Update failed. No rows were affected.");
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void addFileToDB(int userId, String fileName, String fileContent) {
        try {
            String sql = "INSERT INTO Files (users_Id, files_Name, files_Content) VALUES (?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, userId);
            stmt.setString(2, fileName);
            stmt.setString(3, fileContent);
            stmt.executeUpdate();
            System.out.println("File successfully saved in database.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

 public ObservableList<FileData> getFilesFromDB(int userId) {
        ObservableList<FileData> fileList = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Files WHERE users_Id = ?";

        try (Connection conn = DriverManager.getConnection(fileName);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                FileData file = new FileData(
                    rs.getInt("id"),
                    rs.getInt("users_Id"),
                    rs.getString("files_Name"),
                    rs.getString("files_Content"),
                    rs.getString("creationDate")
                );
                fileList.add(file);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return fileList;
    }
 
 public boolean deleteFileFromDB(String fileName, int userId) {
        String sql = "DELETE FROM Files WHERE files_Name = ? AND users_Id = ?";
        try (Connection connection = DriverManager.getConnection(fileName);
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, fileName);
            pstmt.setInt(2, userId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            Logger.getLogger(DB.class.getName()).log(Level.SEVERE, "Error deleting file from database", e);
            return false;
        }
    }

//    public static void main(String[] args) throws InvalidKeySpecException {
//        DB myObj = new DB();
//        myObj.log("-------- Simple Tutorial on how to make JDBC connection to SQLite DB ------------");
//        myObj.log("\n---------- Drop table ----------");
//        myObj.delTable(myObj.getTableName());
//        myObj.log("\n---------- Create table ----------");
//        myObj.createTable(myObj.getTableName());
//        myObj.log("\n---------- Adding Users ----------");
//        myObj.addDataToDB("ntu-user", "12z34");
//        myObj.addDataToDB("ntu-user2", "12yx4");
//        myObj.addDataToDB("ntu-user3", "a1234");
//        myObj.log("\n---------- get Data from the Table ----------");
//        myObj.getDataFromTable(myObj.getTableName());
//        myObj.log("\n---------- Validate users ----------");
//        String[] users = new String[]{"ntu-user", "ntu-user", "ntu-user1"};
//        String[] passwords = new String[]{"12z34", "1235", "1234"};
//        String[] messages = new String[]{"VALID user and password",
//            "VALID user and INVALID password", "INVALID user and VALID password"};
//
//        for (int i = 0; i < 3; i++) {
//            System.out.println("Testing " + messages[i]);
//            if (myObj.validateUser(users[i], passwords[i], myObj.getTableName())) {
//                myObj.log("++++++++++VALID credentials!++++++++++++");
//            } else {
//                myObj.log("----------INVALID credentials!----------");
//            }
//        }
//    }
}