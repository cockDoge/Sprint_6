package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class LionParameterizedTest {

    private final String sex;
    private final boolean expectHasMane;
    private final boolean expectException;

    @Mock
    Predator predator;

    public LionParameterizedTest(String sex, boolean expectHasMane, boolean expectException) {
        this.sex = sex;
        this.expectHasMane = expectHasMane;
        this.expectException = expectException;
    }

    @Parameterized.Parameters
    public static Object[] getLionSex() {
        return new Object[][]{
                {"Самец", true, false},
                {"Самка", false, false},
                {"Огурец", false, true}
        };
    }

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testLionSex() throws Exception {

        if (expectException) {
            try {
                new Lion(sex, predator);
                assertTrue("Тут должна выпасть ошибка", false);
            } catch (Exception e) {
                assertEquals("Используйте допустимые значения пола животного - самец или самка", e.getMessage());
            }
        } else {
            Lion lion = new Lion(sex, predator);
            assertEquals(expectHasMane, lion.doesHaveMane());
        }
    }
}

