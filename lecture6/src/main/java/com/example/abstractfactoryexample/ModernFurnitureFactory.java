package com.example.abstractfactoryexample;

class ModernFurnitureFactory implements FurnitureFactory {
    public Sofa createSofa() {
        return new ModernSofa();
    }
    public Chair createChair() {
        return new ModernChair();
    }
    public CoffeeTable createCoffeeTable() {
        return new ModernCoffeeTable();
    }
}