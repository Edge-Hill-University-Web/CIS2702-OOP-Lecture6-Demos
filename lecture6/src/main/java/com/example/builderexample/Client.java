package com.example.builderexample;

public class Client {
    public static void main(String[] args) {
        EmailBuilder builder = new StandardEmailBuilder();
        EmailDirector director = new EmailDirector(builder);

        EmailMessage email1 = director.constructStandardEmail();
        System.out.println(email1);

        EmailMessage email2 = director.constructSimpleEmail();
        System.out.println(email2);
    }
}