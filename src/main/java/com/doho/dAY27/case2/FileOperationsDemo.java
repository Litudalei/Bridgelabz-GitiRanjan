package com.doho.dAY27.case2;

import java.io.File;
import java.io.IOException;

public class FileOperationsDemo {

    public static void main(String[] args) {
        // Paths (you can change these)
        String dirPath = "DemoFolder";
        String filePath = dirPath + "/sample.txt";

        // 1. Create Directory
        createDirectory(dirPath);

        // 2. Create Empty File
        createEmptyFile(filePath);

        // 3. Check File Exists
        checkFileExists(filePath);

        // 4. Delete File and Check Again
        deleteFile(filePath);
        checkFileExists(filePath);

        // 5. List Files, Directories and Files with Extension
        listDirectoryContents(dirPath, ".txt");
    }

    // -----------------------------------------------
    // Create Directory
    // -----------------------------------------------
    public static void createDirectory(String path) {
        File dir = new File(path);
        if (!dir.exists()) {
            boolean created = dir.mkdir();
            System.out.println(created ? "Directory created: " + path : "Failed to create directory.");
        } else {
            System.out.println("Directory already exists: " + path);
        }
    }

    // -----------------------------------------------
    // Create Empty File
    // -----------------------------------------------
    public static void createEmptyFile(String path) {
        File file = new File(path);
        try {
            if (file.createNewFile()) {
                System.out.println("Empty file created: " + path);
            } else {
                System.out.println("File already exists: " + path);
            }
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    // -----------------------------------------------
    // Check if File Exists
    // -----------------------------------------------
    public static void checkFileExists(String path) {
        File file = new File(path);
        if (file.exists()) {
            System.out.println("File exists: " + path);
        } else {
            System.out.println("File does NOT exist: " + path);
        }
    }

    // -----------------------------------------------
    // Delete File
    // -----------------------------------------------
    public static void deleteFile(String path) {
        File file = new File(path);
        if (file.exists()) {
            boolean deleted = file.delete();
            System.out.println(deleted ? "File deleted: " + path : "Failed to delete file.");
        } else {
            System.out.println("Cannot delete. File does NOT exist: " + path);
        }
    }

    // -----------------------------------------------
    // List Files, Directories, and Files with Extension
    // -----------------------------------------------
    public static void listDirectoryContents(String dirPath, String extension) {
        File dir = new File(dirPath);

        if (!dir.exists()) {
            System.out.println("Directory does not exist: " + dirPath);
            return;
        }

        System.out.println("\n--- Listing Contents of Directory: " + dirPath + " ---");

        File[] items = dir.listFiles();

        if (items == null || items.length == 0) {
            System.out.println("Directory is empty.");
            return;
        }

        System.out.println("\nAll Files:");
        for (File item : items) {
            if (item.isFile()) System.out.println("  File: " + item.getName());
        }

        System.out.println("\nAll Directories:");
        for (File item : items) {
            if (item.isDirectory()) System.out.println("  Directory: " + item.getName());
        }

        System.out.println("\nFiles with extension '" + extension + "':");
        for (File item : items) {
            if (item.isFile() && item.getName().endsWith(extension)) {
                System.out.println("  " + item.getName());
            }
        }
    }
}

