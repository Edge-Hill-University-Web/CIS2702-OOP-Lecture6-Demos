package com.example.builderexample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class EmailMessage {
    private final String to;
    private final List<String> cc;
    private final String subject;
    private final String body;
    private final List<String> attachments;

    EmailMessage(String to, List<String> cc, String subject, String body, List<String> attachments) {
        this.to = to;
        this.cc = Collections.unmodifiableList(new ArrayList<>(cc));
        this.subject = subject;
        this.body = body;
        this.attachments = Collections.unmodifiableList(new ArrayList<>(attachments));
    }

    public String getTo() { return to; }
    public List<String> getCc() { return cc; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public List<String> getAttachments() { return attachments; }

    @Override
    public String toString() {
        return """
               Email[
                 To: %s,
                 CC: %s,
                 Subject: %s,
                 Body: %s,
                 Attachments: %s
               ]
               """.formatted(to, cc, subject, body, attachments);
    }
}