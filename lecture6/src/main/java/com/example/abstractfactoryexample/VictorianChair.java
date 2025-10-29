package com.example.abstractfactoryexample;

class VictorianChair implements Chair {
    public void sitOn() {
        System.out.println("Sitting on carved wooden Victorian chair");
    }
    public String getStyle() {
        return "Victorian";
    }
}