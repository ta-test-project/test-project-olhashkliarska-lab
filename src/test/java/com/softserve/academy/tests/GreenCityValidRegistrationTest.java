package com.softserve.academy.tests;

import com.softserve.academy.model.User;
import com.softserve.academy.repository.UserRepository;
import com.softserve.academy.runner.BaseTest;
import com.softserve.academy.service.RegistrationService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GreenCityValidRegistrationTest extends BaseTest {

    private static final String SUCCESS_REGISTRATION_MESSAGE = "successfully registered";

    static Stream<User> validUsers() {
        return UserRepository.getUsersFromCsv().stream();
    }

    @ParameterizedTest(name = "Registration with user: {0}")
    @MethodSource("validUsers")
    @DisplayName("Check valid user registration")
    void checkValidUserRegistration(User user) {
        RegistrationService registrationService = new RegistrationService(driver, wait);

        registrationService.registerUser(user);

        String actualMessage = registrationService.getSuccessMessageText();

        assertTrue(
                actualMessage.contains(SUCCESS_REGISTRATION_MESSAGE),
                "Success message should contain: " + SUCCESS_REGISTRATION_MESSAGE
        );
    }
}
