package com.example;

import org.hamcrest.MatcherAssert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;

public class FelineBehaviorTest {

    private Feline subject;

    @Before
    public void setUp() {
        subject = new Feline();
    }

    @Test
    public void shouldReportFelineFamily() {
        MatcherAssert.assertThat("Семейство должно быть кошачьим",
                subject.getFamily(),
                is("Кошачьи"));
    }

    @Test
    public void shouldReturnDefaultKittenCount() {
        MatcherAssert.assertThat("По умолчанию ожидается один котёнок",
                subject.getKittens(),
                is(1));
    }

    @Test
    public void shouldReturnCustomKittenCount() {
        MatcherAssert.assertThat("Должно вернуться переданное количество",
                subject.getKittens(7),
                is(7));
    }

    @Test
    public void shouldReturnPredatorDiet() throws Exception {
        MatcherAssert.assertThat("Хищник должен есть животных, птиц и рыбу",
                subject.eatMeat(),
                equalTo(List.of("Животные", "Птицы", "Рыба")));
    }
}