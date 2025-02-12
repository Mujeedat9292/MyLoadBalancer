/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxapplication1;

import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.EncryptionMethod;
import java.io.File;

/**
 *
 * @author ntu-user
 */
public class AESEncryptionUtility {
    private static final String PASSWORD = "securepassword123"; // Change for security

    public static void encryptFile(String filePath, String encryptedZipPath) {
        try {
            ZipParameters zipParameters = new ZipParameters();
            zipParameters.setEncryptFiles(true);
            zipParameters.setCompressionLevel(CompressionLevel.MAXIMUM);
            zipParameters.setEncryptionMethod(EncryptionMethod.AES);

            ZipFile zipFile = new ZipFile(encryptedZipPath, PASSWORD.toCharArray());
            zipFile.addFile(new File(filePath), zipParameters);
            System.out.println("File successfully encrypted: " + encryptedZipPath);
        } catch (ZipException e) {
            e.printStackTrace();
        }
    }

    public static void decryptFile(String encryptedZipPath, String outputFolder) {
        try {
            ZipFile zipFile = new ZipFile(encryptedZipPath, PASSWORD.toCharArray());
            zipFile.extractAll(outputFolder);
            System.out.println("File successfully decrypted to: " + outputFolder);
        } catch (ZipException e) {
            e.printStackTrace();
        }
    }
    
}