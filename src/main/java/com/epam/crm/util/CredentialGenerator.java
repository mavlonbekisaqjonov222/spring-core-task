package com.epam.crm.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Component;

import java.util.Set;


@Slf4j
@Component
public class CredentialGenerator {
    private static final int PASSWORD_LENGTH = 10;

    public String generateUsername(String firstName, String lastName, Set<String> existingUsernames) {
        String base = firstName + "." + lastName;
        String candidate = base;
        int serial = 1;
        while (existingUsernames.contains(candidate)) {
            candidate = base + serial;
            serial++;
        }
        log.debug("Generated username: {}", candidate);
        return candidate;
    }

    public String generatePassword() {
        String password = RandomStringUtils.randomAlphanumeric(PASSWORD_LENGTH);
        log.debug("Generated password of length {}", PASSWORD_LENGTH);
        return password;
    }
}
