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
    private final boolean expectException;

    public AnimalParameterizedTest(String animalKind, List<String> expectedFood, boolean expectException) {
        this.animalKind = animalKind;
        this.expectedFood = expectedFood;
        this.expectException = expectException;
    }

    @Parameterized.Parameters
    public static Object[] getFoodData() {
        return new Object[][]{
                {"Хищник", Arrays.asList("Животные", "Птицы", "Рыба"), false},
                {"Травоядное", Arrays.asList("Трава", "Различные растения"), false},
                {"Огурец", null, true}
        };
    }

    @Test
    public void testGetFood() throws Exception {
        Animal animal = new Animal();

        if (expectException) {
            try {
                animal.getFood(animalKind);
                assertTrue("Тут должна выпасть ошибка", false);
            } catch (Exception e) {
                assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", e.getMessage());
            }
        } else {
            List<String> promisedFood = animal.getFood(animalKind);
            assertEquals(expectedFood, promisedFood);
        }
    }

}