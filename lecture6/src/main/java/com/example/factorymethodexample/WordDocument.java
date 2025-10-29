package com.example.factorymethodexample;

class WordDocument implements Document {
    public void open() {
        System.out.println("Opening Word document");
    }

    public void save() {
        System.out.println("Saving as DOCX");
    }

    public String getType() {
        return "Word";
    }
}