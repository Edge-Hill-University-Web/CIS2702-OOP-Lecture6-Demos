package com.example.abstractfactoryexample;

// Concrete Factory - Victorian
class VictorianFurnitureFactory implements FurnitureFactory {
    public Sofa createSofa() {
        return new VictorianSofa();
    }
    public Chair createChair() {
        return new VictorianChair();
    }
    public CoffeeTable createCoffeeTable() {
        return new VictorianCoffeeTable();
    }
}