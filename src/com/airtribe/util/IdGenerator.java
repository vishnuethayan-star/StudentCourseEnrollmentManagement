package com.airtribe.util;

public class IdGenerator {
    private static int currentId = 100;

    public static int generateId() {
        return currentId++;
    }

    public static void resetId() {
        currentId = 100;
    }

    public static int getCurrentId() {
        return currentId;
    }
}
