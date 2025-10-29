package com.example.abstractfactoryexample;

class VictorianSofa implements Sofa {

    public void sitOn() {
        System.out.println("Sitting on ornate Victorian sofa");
    }
    public String getStyle() {
        return "Victorian";
    }
}