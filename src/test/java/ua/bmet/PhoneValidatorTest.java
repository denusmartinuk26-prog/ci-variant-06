
package ua.bmet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PhoneValidatorTest {

    @Test
    void validUaMobileNumber() {
        assertTrue(PhoneValidator.isUaMobile("+380501234567"));
    }

    @Test
    void invalidUaMobileNumber() {
        assertFalse(PhoneValidator.isUaMobile("0501234567"));
    }

    @Test
    void normalizeLocalNumber() {
        assertEquals(
                "+380501234567",
                PhoneValidator.normalize("0501234567")
        );
    }

    @Test
    void normalizeInternationalNumber() {
        assertEquals(
                "+380671234567",
                PhoneValidator.normalize("+380671234567")
        );
    }

    @Test
    void wrongNumberReturnsFalse() {
        assertFalse(PhoneValidator.isUaMobile("+48123456789"));
    }

    @Test
    void emptyNumberThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> PhoneValidator.isUaMobile("")
        );
    }

    @Test
    void nullNumberThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> PhoneValidator.normalize(null)
        );
    }

    @Test
    void wrongFormatThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> PhoneValidator.normalize("12345")
        );
    }
}
