package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineParameterizedTest {

    private final int input;
    private final int expected;

    public FelineParameterizedTest(int input, int expected) {
        this.input = input;
        this.expected = expected;
    }

    @Parameterized.Parameters
    public static Object[] getKittensCount() {
        return new Object[][]{
                {5, 5},
                {0, 0},
                {1, 1}
        };
    }

    @Test
    public void testShouldReturnCorrectKittensNumber() {
        Feline feline = new Feline();
        int actual = feline.getKittens(input);
        assertEquals(expected, actual);
    }
}
