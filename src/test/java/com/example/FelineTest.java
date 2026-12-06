package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class FelineTest {

    @Spy
    private Feline feline;

    @Test
    public void testEatMeat() throws Exception {
        List<String> food = feline.eatMeat();
        assertEquals(Arrays.asList("Животные", "Птицы", "Рыба"), food);
        Mockito.verify(feline).getFood("Хищник");
    }

    @Test
    public void testGetFood() throws Exception {
        List<String> food = feline.getFood();
        assertEquals(Arrays.asList("Животные", "Птицы", "Рыба"), food);
        Mockito.verify(feline).getFood("Хищник");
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
