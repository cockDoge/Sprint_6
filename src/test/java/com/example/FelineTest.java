package com.example;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class FelineTest {

    private final Feline feline = new Feline();


    @Test
    public void testEatMeat() throws Exception {
        List<String> expected = Arrays.asList("Животные", "Птицы", "Рыба");
        List<String> actual = feline.eatMeat();
        assertEquals(expected, actual);

    }

    @Test
    public void testGetFood() throws Exception {
        List<String> expected = Arrays.asList("Животные", "Птицы", "Рыба");
        List<String> actual = feline.getFood();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetFamily() {
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensNotDefault() {
        assertEquals(5, feline.getKittens(5));
    }

    @Test
    public void testGetKittensDefault() {
        assertEquals(1, feline.getKittens());
    }
}
