package com.example.factorymethodexample;

// Concrete Products
class PDFDocument implements Document {
    public void open() {
        System.out.println("Opening PDF document");
    }

    public void save() {
        System.out.println("Saving as PDF");
    }

    public String getType() {
        return "PDF";
    }
}