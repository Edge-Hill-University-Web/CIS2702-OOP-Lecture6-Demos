package com.example.singletonexample;

public class DatabaseConnector {

    //private static instance
    private static DatabaseConnector instance;

    // Simulated connection object (for demo purposes)
    private boolean connected = false;

    // Private constructor to prevent direct instantiation
    private DatabaseConnector() {
        // Simulate establishing a connection
        connect();
    }

    //Public method to access the single instance
    public static synchronized DatabaseConnector getInstance() {
        if (instance == null) {
            instance = new DatabaseConnector();
        }
        return instance;
    }

    // Simulate connecting to a database
    private void connect() {
        connected = true;
        System.out.println("Connected to the database.");
    }

    // Simulate running a query
    public void runQuery(String query) {
        if (!connected) {
            System.out.println("Not connected to the database!");
            return;
        }
        System.out.println("Running query: " + query);
    }

    // Simulate closing the connection
    public void disconnect() {
        if (connected) {
            connected = false;
            System.out.println("Disconnected from the database.");
        } else {
            System.out.println("No active connection to close.");
        }
    }
}