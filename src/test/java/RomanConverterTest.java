import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.rahbek.InvalidRomanNumeralException;
import com.rahbek.RomanConverter;

class RomanConverterTest {

    private RomanConverter romanConverter;

    @BeforeEach
    void setUp() { 
        romanConverter = new RomanConverter();
    }

    // ====================================Positive tests====================================
    @ParameterizedTest
    @CsvSource({
        "I, 1",
        "V, 5",
        "X, 10",
        "L, 50",
        "C, 100",
        "D, 500",
        "M, 1000"
    })
    void testBaseNumerals(String roman, int expected) { 
        // Act
        int result = romanConverter.toInteger(roman);

        // Assert
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
        "MDCCCLXVII, 1867",
        "MMMDCCCLXXXVIII, 3888",
        "DCLXVI, 666"
    })
    void testLargerValuesPrecedingSmallerKeepValue(String roman, int expected) {
        // Act
        int result = romanConverter.toInteger(roman);

        // Assert
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
        "IV, 4",
        "IX, 9",
        "XL, 40",
        "XC, 90",
        "CD, 400",
        "CM, 900",
        "XCIV, 94",
        "MCMXCIV, 1994"
    })
    void testSubtractiveNumerals(String roman, int expected) { 
        // Act
        int result = romanConverter.toInteger(roman);

        // Assert
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
        "MMMCMXCIX, 3999"
    })
    void testMaxValue(String roman, int expected) {
        // Act
        int result = romanConverter.toInteger(roman);

        // Assert
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({
        "iv, 4",
        "mCmXcIv, 1994"
    })
    void testLowerAndMixedCaseInputs(String roman, int expected) {
        // Act
        int result = romanConverter.toInteger(roman);

        // Assert
        assertEquals(expected, result);
    }

    // ====================================Negative tests====================================

    @Test
    void testInputIsNullThrowsError() { 
        // Arrange 
        String nullString = null; 

        assertInvalidRomanNumeral(nullString);
    }

    @Test
    void testInputIsEmptyThrowsError() { 
        // Arrange 
        String emptyString = ""; 

        assertInvalidRomanNumeral(emptyString);
    }

    @Test
    void testInputIsEmptySpaceThrowsError() { 
        // Arrange 
        String emptyWithSpaceString = " "; 

        assertInvalidRomanNumeral(emptyWithSpaceString);
    }

    @ParameterizedTest
    @CsvSource({
        "ABC",
        "X1",
        "X V"
    })
    void testInvalidCharacters(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    @ParameterizedTest
    @CsvSource({
        "IXX",
        "IXIX",
        "IVIV",
        "VIV",
        "XXXIVIVIVIV"
    })
    void testNonCanonicalNumerals(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    @ParameterizedTest
    @CsvSource({
        "IIII",
        "XXXX",
        "CCCC",
        "MMMM",
        "VIIII",
        "MCCCCLX"
    })
    void testAboveThreeRepeatedNumerals(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    @ParameterizedTest
    @CsvSource({
        "VV",
        "LL",
        "DD"
    })
    void testRepeatedFiveFiftyFiveHundred(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    @ParameterizedTest
    @CsvSource({
        "IL",
        "IC",
        "ID",
        "IM",
        "XD",
        "XM",
        "VX",
        "LC",
        "DM"
    })
    void testInvalidSubtractiveNumerals(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    @ParameterizedTest
    @CsvSource({
        "IIV",
        "IIX",
        "XXC",
        "CCD"
    })
    void testDoubleSubtractiveNumerals(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    @ParameterizedTest
    @CsvSource({
        "MMMM",
        "MMMMCMXCIX"
    })
    void testValuesAboveMaxLimit(String roman) {
        assertInvalidRomanNumeral(roman);
    }

    private void assertInvalidRomanNumeral(String roman) {
        InvalidRomanNumeralException exception = assertThrows(
            InvalidRomanNumeralException.class,
            () -> romanConverter.toInteger(roman)
        );
        assertNotNull(exception.getMessage());
    }
}
