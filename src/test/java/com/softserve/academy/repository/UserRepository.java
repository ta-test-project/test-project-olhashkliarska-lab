package com.softserve.academy.repository;

import com.softserve.academy.model.User;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class UserRepository {

    private static final String CSV_FILE = "/registration_data.csv";

    private UserRepository() {
    }

    public static List<User> getUsersFromCsv() {
        InputStream inputStream = UserRepository.class.getResourceAsStream(CSV_FILE);

        if (inputStream == null) {
            throw new RuntimeException("CSV file cannot be found: " + CSV_FILE);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            return reader.lines()
                    .skip(1)
                    .map(UserRepository::mapCsvLineToUser)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Cannot read users from CSV file", e);
        }
    }

    private static User mapCsvLineToUser(String line) {
        String[] values = line.split(",");

        String email = generateUniqueEmail(values[0]);
        String name = values[1];
        String password = values[2];

        return new User(email, name, password);
    }

    private static String generateUniqueEmail(String email) {
        return "test" + UUID.randomUUID().toString().substring(0, 8) + email;
    }
}