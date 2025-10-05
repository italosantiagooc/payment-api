package com.payment.domain.valueobject;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Email Value Object Tests")
class EmailTest {

    @Test
    @DisplayName("Should create email with valid format")
    void shouldCreateEmail_WithValidFormat() {
        String validEmail = "test@example.com";

        Email email = new Email(validEmail);

        assertNotNull(email);
        assertEquals("test@example.com", email.getValue());
    }

    @Test
    @DisplayName("Should convert email to lowercase")
    void shouldConvertEmail_ToLowercase() {
        String upperCaseEmail = "TEST@EXAMPLE.COM";

        Email email = new Email(upperCaseEmail);

        assertEquals("test@example.com", email.getValue());
    }

    @Test
    @DisplayName("Should handle mixed case email")
    void shouldHandleMixedCase_Email() {
        String mixedCaseEmail = "TeSt@ExAmPlE.CoM";

        Email email = new Email(mixedCaseEmail);

        assertEquals("test@example.com", email.getValue());
    }

    @Test
    @DisplayName("Should create email using factory method")
    void shouldCreateEmail_UsingFactoryMethod() {
        String validEmail = "user@domain.org";

        Email email = Email.of(validEmail);

        assertNotNull(email);
        assertEquals("user@domain.org", email.getValue());
    }

    @Test
    @DisplayName("Should throw exception when email is null")
    void shouldThrowException_WhenEmailIsNull() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Email(null)
        );
        assertEquals("Email cannot be null or blank", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when email is blank")
    void shouldThrowException_WhenEmailIsBlank() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Email("   ")
        );
        assertEquals("Email cannot be null or blank", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when email is empty")
    void shouldThrowException_WhenEmailIsEmpty() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Email("")
        );
        assertEquals("Email cannot be null or blank", exception.getMessage());
    }

    @ParameterizedTest
    @DisplayName("Should throw exception for invalid email formats")
    @ValueSource(strings = {
        "invalid-email",
        "@domain.com",
        "user@",
        "user@domain",
        "user.domain.com",
        "user@@domain.com",
        "user@domain.c"
    })
    void shouldThrowException_ForInvalidEmailFormats(String invalidEmail) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Email(invalidEmail)
        );
        assertEquals("Invalid email format", exception.getMessage());
    }

    @Test
    @DisplayName("Should be equal when emails have same value")
    void shouldBeEqual_WhenEmailsHaveSameValue() {
        Email email1 = new Email("test@example.com");
        Email email2 = new Email("TEST@EXAMPLE.COM");

        assertEquals(email1, email2);
        assertEquals(email1.hashCode(), email2.hashCode());
    }

    @Test
    @DisplayName("Should not be equal when emails have different values")
    void shouldNotBeEqual_WhenEmailsHaveDifferentValues() {
        Email email1 = new Email("test1@example.com");
        Email email2 = new Email("test2@example.com");

        assertNotEquals(email1, email2);
    }

    @Test
    @DisplayName("Should not be equal to null")
    void shouldNotBeEqual_ToNull() {
        Email email = new Email("test@example.com");

        assertNotEquals(email, null);
    }

    @Test
    @DisplayName("Should not be equal to different type")
    void shouldNotBeEqual_ToDifferentType() {
        Email email = new Email("test@example.com");
        String string = "test@example.com";

        assertNotEquals(email, string);
    }

    @Test
    @DisplayName("Should return correct string representation")
    void shouldReturnCorrect_StringRepresentation() {
        Email email = new Email("test@example.com");

        String result = email.toString();

        assertEquals("test@example.com", result);
    }

    @Test
    @DisplayName("Should handle email with numbers and special characters")
    void shouldHandleEmail_WithNumbersAndSpecialCharacters() {
        String emailWithSpecialChars = "user.name+tag123@domain-name.co.uk";

        Email email = new Email(emailWithSpecialChars);

        assertEquals("user.name+tag123@domain-name.co.uk", email.getValue());
    }
}
