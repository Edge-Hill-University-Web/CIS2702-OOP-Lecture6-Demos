package com.example.abstractfactoryexample;

// Concrete Factory - Art Deco
class ArtDecoFurnitureFactory implements FurnitureFactory {
    public Sofa createSofa() {
        return new ArtDecoSofa();
    }
    public Chair createChair() {
        return new ArtDecoChair();
    }
    public CoffeeTable createCoffeeTable() {
        return new ArtDecoCoffeeTable();
    }
}