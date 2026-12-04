package com.example;

import org.hamcrest.MatcherAssert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;

@RunWith(MockitoJUnitRunner.class)
public class CatBehaviorTest {

    @Mock
    private Feline predator;

    private Cat cat;

    @Before
    public void setUp() {
        cat = new Cat(predator);
    }

    @Test
    public void shouldProduceMeowSound() {
        MatcherAssert.assertThat("Кошка должна издавать звук 'Мяу'",
                cat.getSound(),
                is("Мяу"));
    }

    @Test
    public void shouldObtainFoodFromPredator() throws Exception {
        List<String> predatorDiet = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(predator.eatMeat()).thenReturn(predatorDiet);

        MatcherAssert.assertThat("Кошка должна получать еду хищника",
                cat.getFood(),
                equalTo(predatorDiet));
    }
}