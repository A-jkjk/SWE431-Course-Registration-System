package registration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

class InputValidatorTest {

    private final InputValidator validator =
            new InputValidator();

    @Test
    void validStudentId() {
        assertDoesNotThrow(() ->
                validator.validateStudentId("220513508"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
        "22051350",
        "2205135080",
        "22051A508"
    })
    void invalidStudentId(String id) {
        assertThrows(IllegalArgumentException.class, () ->
                validator.validateStudentId(id));
    }

    @Test
    void validCourseCode() {
        assertDoesNotThrow(() ->
                validator.validateCourseCode("SWE431"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
        "SWE43",
        "SWE4310",
        "swe431",
        "SW431",
        "SWEE431",
        "SWE43A"
    })
    void invalidCourseCode(String code) {
        assertThrows(IllegalArgumentException.class, () ->
                validator.validateCourseCode(code));
    }
}