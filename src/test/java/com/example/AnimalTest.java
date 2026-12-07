package com.example;

import org.junit.Test;

import static org.junit.Assert.*;

public class AnimalTest {

    Animal animal = new Animal();

    @Test
    public void testGetFamily() {
        String expected = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        assertEquals(expected, animal.getFamily());
    }

    @Test(expected = Exception.class)
    public void testGetFoodThrowsExceptionForWrongAnimalKind() throws Exception {
        animal.getFood("Огурец");
    }
}