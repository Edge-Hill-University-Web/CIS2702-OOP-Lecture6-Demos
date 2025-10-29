package com.example.abstractfactoryexample;

class Room {
    private Sofa sofa;
    private Chair chair;
    private CoffeeTable table;
    
    public Room(FurnitureFactory factory) {
        sofa = factory.createSofa();
        chair = factory.createChair();
        table = factory.createCoffeeTable();
    }
    
    public void describe() {
        System.out.println("Room furnished with:");
        System.out.println("- " + sofa.getStyle() + " sofa");
        System.out.println("- " + chair.getStyle() + " chair");
        System.out.println("- " + table.getStyle() + " coffee table");
    }
}
