package com.example.factorymethodexample;

// Creator (abstract class)
abstract class DocumentCreator {
    // Factory method
    protected abstract Document createDocument();

    // Template method using factory method
    public void newDocument() {
        Document doc = createDocument();
        doc.open();
        System.out.println("New " + doc.getType() + " document ready");
    }
}