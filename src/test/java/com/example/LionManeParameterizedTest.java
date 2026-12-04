package com.example;

import org.hamcrest.MatcherAssert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.Collection;

import static org.hamcrest.CoreMatchers.is;

@RunWith(Parameterized.class)
public class LionManeParameterizedTest {

    private final String lionSex;
    private final boolean expectedManePresence;
    private Feline predator;

    public LionManeParameterizedTest(String lionSex, boolean expectedManePresence) {
        this.lionSex = lionSex;
        this.expectedManePresence = expectedManePresence;
    }

    @Parameterized.Parameters(name = "Проверка гривы для пола: {0}")
    public static Collection<Object[]> provideSexData() {
        return Arrays.asList(new Object[][]{
                {"Самец", true},
                {"Самка", false}
        });
    }

    @Before
    public void setUp() {
        predator = Mockito.mock(Feline.class);
    }

    @Test
    public void shouldHaveManeAccordingToSex() throws Exception {
        Lion lion = new Lion(predator, lionSex);
        MatcherAssert.assertThat("Наличие гривы должно соответствовать полу льва",
                lion.doesHaveMane(),
                is(expectedManePresence));
    }
}