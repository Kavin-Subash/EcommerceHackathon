package com.ecom;

public class TestData {

    public static UserData getTestUser() {

        long uniqueId = System.currentTimeMillis() / 1000;

        UserData user = new UserData();

        user.setFirstName("Test");
        user.setLastName("User");
        user.setUsername("testuser" + uniqueId);
        user.setEmail("testuser" + uniqueId + "@example.com");
        user.setPassword("MyP@ssw0rd123");
        user.setDay("15");
        user.setMonth("5"); // May
        user.setYear("1990");
        user.setAddress("123 Automation Lane");
        user.setCity("Pune");
        user.setState("Maharashtra");
        user.setZipcode("411001");
        user.setMobileNumber("9876543210");

        return user;
    }
}