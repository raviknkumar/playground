package org.example;

import java.sql.Timestamp;

public class LomkbokDemoMain {
    public static void main(String[] args) {
        String TEST_PREFIX = "test_";
        String token = "abc";
        if(token.startsWith(TEST_PREFIX)) {
            System.out.println(token.substring(TEST_PREFIX.length()));
        } else {
            System.out.println(token);
        }
    }

    private static String getDate(Timestamp dodStartTime) {
        return new java.sql.Date(dodStartTime.getTime()).toString();
    }
}