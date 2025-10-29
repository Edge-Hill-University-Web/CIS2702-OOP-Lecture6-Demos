package com.example.factorymethodexample;

class Demo {

    public static void main(String[] args) {

        // Usage
        DocumentCreator creator = new PDFCreator();
        creator.newDocument(); // Creates and opens a PDF

        creator = new WordCreator();
        creator.newDocument(); // Creates and opens a Word doc
    }

}
