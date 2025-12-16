package com.ibss.util;

public class HashGenerator {

    public static void main(String[] args) {

        // CHANGE PASSWORD HERE
        String plainPassword = "user123"; // or user123

        String hash = PasswordUtil.hashPassword(plainPassword);

        System.out.println("Password  : " + plainPassword);
        System.out.println("Hash      : " + hash);
        System.out.println("Length    : " + hash.length());
    }
}
