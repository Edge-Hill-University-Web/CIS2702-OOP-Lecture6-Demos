package com.example.singletonexample;

public class Client {
    public static void main(String[] args) {
        
        DatabaseConnector connector = DatabaseConnector.getInstance();
        connector.runQuery("SELECT * FROM users;");
        connector.disconnect();

        // Since a singleton design pattern is in use the object that is returned by getInstance() is the same.
        DatabaseConnector connector2 = DatabaseConnector.getInstance();  

        // Cant initialise a new DatabaseConnector since it is a singleton.
        //DatabaseConnector connector3 = new DatabaseConnector();
        
        System.out.println("Exit");

    }
}