package com.example.builderexample;

import java.util.ArrayList;
import java.util.List;

class StandardEmailBuilder implements EmailBuilder {
    private String to;
    private final List<String> cc = new ArrayList<>();
    private String subject = "";
    private String body = "";
    private final List<String> attachments = new ArrayList<>();

    public EmailBuilder to(String address) {
        this.to = address;
        return this;
    }

    public EmailBuilder cc(String address) {
        this.cc.add(address);
        return this;
    }

    public EmailBuilder subject(String subject) {
        this.subject = subject;
        return this;
    }

    public EmailBuilder body(String body) {
        this.body = body;
        return this;
    }

    public EmailBuilder attach(String filePath) {
        this.attachments.add(filePath);
        return this;
    }

    public EmailMessage build() {
        if (to == null || to.isBlank()) {
            throw new IllegalStateException("Recipient (to) is required");
        }
        return new EmailMessage(to, cc, subject, body, attachments);
    }
}