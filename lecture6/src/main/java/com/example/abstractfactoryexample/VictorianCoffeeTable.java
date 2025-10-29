package com.example.abstractfactoryexample;

class VictorianCoffeeTable implements CoffeeTable {
    public void placeItems() {
        System.out.println("Placing items on mahogany coffee table");
    }
    public String getStyle() {
        return "Victorian";
    }
}