package com.example.abstractfactoryexample;

class ArtDecoCoffeeTable implements CoffeeTable {
    public void placeItems() {
        System.out.println("Placing items on mirrored coffee table");
    }
    public String getStyle() {
        return "Art Deco";
    }
}