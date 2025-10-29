package com.example.builderexample;

interface EmailBuilder {
    EmailBuilder to(String address);
    EmailBuilder cc(String address);
    EmailBuilder subject(String subject);
    EmailBuilder body(String body);
    EmailBuilder attach(String filePath);
    EmailMessage build();
}
