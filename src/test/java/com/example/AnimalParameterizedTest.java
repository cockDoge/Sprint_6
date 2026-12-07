package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class AnimalParameterizedTest {

    private final String animalKind;
    private final List<String> expectedFood;

    public AnimalParameterizedTest(String animalKind, List<String> expectedFood) {
        this.animalKind = animalKind;
        this.expectedFood = expectedFood;
    }

    @Parameterized.Parameters
    public static Object[] getFoodData() {
        return new Object[][]{
                {"Хищник", Arrays.asList("Животные", "Птицы", "Рыба")},
                {"Травоядное", Arrays.asList("Трава", "Различные растения")}
        };
    }

    @Test
    public void testGetFoodReturnsCorrectList() throws Exception {
        Animal animal = new Animal();
        List<String> actualFood = animal.getFood(animalKind);
        assertEquals(expectedFood, actualFood);
    }

    @Test(expected = Exception.class)
    public void testGetFoodThrowsExceptionForWrongAnimalKind() throws Exception {
        Animal animal = new Animal();
        animal.getFood("Огурец");
    }
}