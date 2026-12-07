package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    Predator predator;

    @Test
    public void testLionIsMale() throws Exception {
        Lion lion = new Lion("Самец", predator);
        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void testLionIsFemale() throws Exception {
        Lion lion = new Lion("Самка", predator);
        assertFalse(lion.doesHaveMane());
    }

    @Test(expected = Exception.class)
    public void testLionWrongSex() throws Exception {
        new Lion("Огурец", predator);
    }


    @Test
    public void testGetFoodReturnsCorrectFood() throws Exception {
        Mockito.when(predator.getFood()).thenReturn(Arrays.asList("Мясцо"));

        Lion lion = new Lion("Самец", predator);
        List<String> food = lion.getFood();

        assertEquals(Arrays.asList("Мясцо"), food);
    }

    @Test
    public void testGetFoodCallsPredator() throws Exception {
        Lion lion = new Lion("Самец", predator);
        lion.getFood();
        Mockito.verify(predator).getFood();
    }

    @Test
    public void testEatMeatReturnsCorrectFood() throws Exception {
        Mockito.when(predator.getFood()).thenReturn(Arrays.asList("Мясной продукт"));

        Lion lion = new Lion("Самка", predator);

        List<String> food = lion.eatMeat();

        assertEquals(Arrays.asList("Мясной продукт"), food);
    }

    @Test
    public void testEatMeatCallsPredator() throws Exception {
        Lion lion = new Lion("Самка", predator);
        lion.eatMeat();
        Mockito.verify(predator).getFood();
    }
}