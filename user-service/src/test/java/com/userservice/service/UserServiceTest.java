package com.userservice.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTest {

    @Test
    void contextLoads() {
        // This test ensures the application context loads successfully
        assertNotNull(new Object());
    }
}
