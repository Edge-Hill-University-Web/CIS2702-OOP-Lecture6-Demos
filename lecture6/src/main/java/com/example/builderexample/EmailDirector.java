package com.example.builderexample;

class EmailDirector {
    
    private final EmailBuilder builder;

    public EmailDirector(EmailBuilder builder) {
        this.builder = builder;
    }

    public EmailMessage constructStandardEmail() {
        return builder
                .to("dan@example.com")
                .cc("team@example.com")
                .subject("Project Update")
                .body("Hello team,\nPlease find attached the project update.")
                .attach("/docs/project-update.pdf")
                .build();
    }

    public EmailMessage constructSimpleEmail() {
        return builder
                .to("info@example.com")
                .subject("Enquiry")
                .body("Hi, I'd like to know more about your services.")
                .build();
    }
}