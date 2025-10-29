package com.example.abstractfactoryexample;

// Concrete Products - Modern Style
class ModernSofa implements Sofa {
    public void sitOn() {
        System.out.println("Sitting on sleek modern sofa");
    }
    public String getStyle() {
        return "Modern";
    }
}