package edu.bsu.cs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeapYearCalculator {
    @Test
    public void is2024LeapYear() {
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }
}
