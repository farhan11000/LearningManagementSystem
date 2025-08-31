package com.lms.utils;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private boolean connected;

    private DatabaseConnection() {
        this.connected = false;
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void connect() {
        this.connected = true;
        System.out.println("Database connected successfully");
    }

    public void disconnect() {
        this.connected = false;
        System.out.println("Database disconnected");
    }

    public boolean isConnected() {
        return connected;
    }
}