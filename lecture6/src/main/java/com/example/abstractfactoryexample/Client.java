package com.example.abstractfactoryexample;

public class Client {
    public static void main(String[] args) {
        // Client chooses style
        String customerPreference = "Modern"; // Could be "Victorian" or "Art Deco"
        
        FurnitureFactory factory;
        
        switch (customerPreference) {
            case "Modern":
                factory = new ModernFurnitureFactory();
                break;
            case "Victorian":
                factory = new VictorianFurnitureFactory();
                break;
            case "Art Deco":
                factory = new ArtDecoFurnitureFactory();
                break;
            default:
                factory = new ModernFurnitureFactory();
        }
        
        // Furnish room with consistent style
        Room livingRoom = new Room(factory);
        livingRoom.describe();
    }
}
