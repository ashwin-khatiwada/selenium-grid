package com.grid.utils;

import com.github.javafaker.Faker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestDataGenerator {

    private static final Faker faker = new Faker();

    public static String generateFirstName() {
        return faker.name().firstName();
    }

    public static String generateLastName() {
        return faker.name().lastName();
    }

    public static String generateMiddleName() {
        return faker.name().firstName();
    }

    public static String generateEmail() {
        return faker.internet().emailAddress();
    }

    public static String generatePhoneNumber() {
        return faker.phoneNumber().phoneNumber();
    }

    public static String generateUsername() {
        return faker.name().username();
    }

    public static String generatePassword() {
        return faker.internet().password(8, 16, true, true);
    }

    public static String generateTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    }

    public static String generateRandomString(int length) {
        return faker.lorem().characters(length);
    }

    public static int generateRandomNumber(int min, int max) {
        return faker.number().numberBetween(min, max);
    }
}
