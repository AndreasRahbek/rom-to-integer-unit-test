package com.rahbek;

import java.util.Map;
import java.util.Set;

public class RomanConverter {

    private static final Map<Character, Integer> VALUES = Map.of(
        'I', 1,
        'V', 5,
        'X', 10,
        'L', 50,
        'C', 100,
        'D', 500,
        'M', 1000
    );

    private static final Map<Character, Set<Character>> VALID_SUBTRACTIONS = Map.of(
        'I', Set.of('V', 'X'),
        'X', Set.of('L', 'C'),
        'C', Set.of('D', 'M')
    );

    public int toInteger(String input) throws InvalidRomanNumeralException {
        if (input == null || input.isBlank()) {
            throw new InvalidRomanNumeralException("Input cannot be null or empty");
        }

        char[] chars = input.toUpperCase().toCharArray();

        int result = 0;
        int previousValue = 0;
        int repeatCount = 1;
        boolean lastWasSubtraction = false;

        for (int i = chars.length - 1; i >= 0; i--) {
            char currentChar = chars[i];
            int currentValue = getValue(currentChar);

            // validate repititions
            if (i < chars.length - 1 && currentChar == chars[i + 1]) {
                repeatCount++;

                if (currentChar == 'V' || currentChar == 'L' || currentChar == 'D') {
                    throw new InvalidRomanNumeralException(currentChar + " cannot be repeated");
                }

                if (repeatCount > 3) {
                    throw new InvalidRomanNumeralException("Cannot repeat " + currentChar + " more than 3 times");
                }

                if (lastWasSubtraction) {
                    throw new InvalidRomanNumeralException(
                        "Invalid numeral: repetition after subtraction"
                    );
                }
            } else {
                repeatCount = 1;
            }

            // subtraction
            if (currentValue < previousValue) {
                char nextChar = chars[i + 1];

                if (repeatCount > 1) {
                    throw new InvalidRomanNumeralException(
                        "Invalid roman numeral: cannot subtract from repeated numeral " + nextChar
                    );
                }

                validateSubtraction(currentChar, nextChar);
                result -= currentValue;
                lastWasSubtraction = true;
            } else {
                result += currentValue;
                lastWasSubtraction = false;
            }

            previousValue = currentValue;

        }

        return result;
    }

    private int getValue(char c) throws InvalidRomanNumeralException {
        Integer value = VALUES.get(c);
        if (value == null) {
            throw new InvalidRomanNumeralException("Invalid roman numeral character: " + c);
        }
        return value;
    }

    private void validateSubtraction(char current, char next) throws InvalidRomanNumeralException {
        Set<Character> allowed = VALID_SUBTRACTIONS.get(current);

        if (allowed == null || !allowed.contains(next)) {
            throw new InvalidRomanNumeralException("Invalid subtraction: " + current + " cannot be subtracted from " + next);
        }
    }

}
