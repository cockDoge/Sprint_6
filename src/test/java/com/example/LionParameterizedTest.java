package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.Assert.assertEquals;


@RunWith(Parameterized.class)
public class LionParameterizedTest {

    private final String sex;
    private final boolean expectHasMane;

    @Mock
    Predator predator;

    public LionParameterizedTest(String sex, boolean expectHasMane) {
        this.sex = sex;
        this.expectHasMane = expectHasMane;
    }

    @Parameterized.Parameters
    public static Object[] getLionSex() {
        return new Object[][]{
                {"Самец", true},
                {"Самка", false}
        };
    }

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testLionCorrectSex() throws Exception {
        Lion lion = new Lion(sex, predator);
        assertEquals(expectHasMane, lion.doesHaveMane());
    }

    @Test(expected = Exception.class)
    public void testLionWrongSex() throws Exception {
        new Lion("Огурец", predator);
    }
}
