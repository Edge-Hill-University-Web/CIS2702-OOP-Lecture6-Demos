package com.example.abstractfactoryexample;

class ModernCoffeeTable implements CoffeeTable {
    public void placeItems() {
        System.out.println("Placing items on glass coffee table");
    }
    public String getStyle() {
        return "Modern";
    }
}
