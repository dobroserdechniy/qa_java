package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FelineTest {

    private final Feline feline = new Feline();

    @Test
    void shouldReturnCorrectFamily() {
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    void shouldReturnOneKittenByDefault() {
        assertEquals(1, feline.getKittens());
    }

    @Test
    void shouldReturnMeatWhenEatMeatIsCalled() throws Exception {
        // Метод eatMeat() вызывает getFood("Хищник") внутри родительского класса Animal
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба"); // Стандартный возврат Animal для хищников
        assertEquals(expectedFood, feline.eatMeat());
    }
}
