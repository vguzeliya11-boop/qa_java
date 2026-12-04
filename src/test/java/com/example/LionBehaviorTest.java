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
public class LionBehaviorTest {

    @Mock
    private Feline predator;

    private Lion maleLion;
    private Lion femaleLion;

    @Before
    public void setUp() throws Exception {
        maleLion = new Lion(predator, "Самец");
        femaleLion = new Lion(predator, "Самка");
    }

    @Test(expected = Exception.class)
    public void shouldThrowExceptionForInvalidSex() throws Exception {
        new Lion(predator, "Неизвестно");
    }

    @Test
    public void shouldDelegateKittenCountToPredator() throws Exception {
        Mockito.when(predator.getKittens()).thenReturn(3);

        MatcherAssert.assertThat("Лев должен делегировать подсчёт котят хищнику",
                maleLion.getKittens(),
                is(3));
    }

    @Test
    public void shouldDelegateFoodRequestToPredator() throws Exception {
        List<String> predatorDiet = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(predator.getFood("Хищник")).thenReturn(predatorDiet);

        MatcherAssert.assertThat("Лев должен получать еду хищника",
                maleLion.getFood(),
                equalTo(predatorDiet));
    }

    @Test
    public void maleShouldHaveMane() {
        MatcherAssert.assertThat("Самец льва должен иметь гриву",
                maleLion.doesHaveMane(),
                is(true));
    }

    @Test
    public void femaleShouldNotHaveMane() {
        MatcherAssert.assertThat("Самка льва не должна иметь гриву",
                femaleLion.doesHaveMane(),
                is(false));
    }
}