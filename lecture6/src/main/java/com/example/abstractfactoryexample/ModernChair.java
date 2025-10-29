package com.example.abstractfactoryexample;

class ModernChair implements Chair {
    public void sitOn() {
        System.out.println("Sitting on minimalist modern chair");
    }
    public String getStyle() {
        return "Modern";
    }
}
