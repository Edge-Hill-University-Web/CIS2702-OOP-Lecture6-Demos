package com.example.abstractfactoryexample;

class ArtDecoSofa implements Sofa {
    public void sitOn() {
        System.out.println("Sitting on geometric Art Deco sofa");
    }
    public String getStyle() {
        return "Art Deco";
    }
}
