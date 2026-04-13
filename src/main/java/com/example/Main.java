package com.example;

public class Main {

    public static void main(String[] args) {

        String result;

        if (args.length > 0) {
            result = "Hello, " + String.join(" ", args) + "!";
        } else {
            result = "Hello, World!";
        }

        System.out.println(result);
    }
}