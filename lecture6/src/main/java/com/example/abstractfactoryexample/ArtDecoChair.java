package com.example.abstractfactoryexample;

class ArtDecoChair implements Chair {
    public void sitOn() {
        System.out.println("Sitting on chrome Art Deco chair");
    }
    public String getStyle() {
        return "Art Deco";
    }
}
