package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class LionTest {

    @Mock
    private Feline feline;

    @Test
    void shouldThrowExceptionWhenSexIsInvalid() {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion(feline, "что угодно");
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }

    @Test
    void shouldReturnCorrectKittensCount() throws Exception {
        Lion lion = new Lion(feline, "Самец");
        Mockito.when(feline.getKittens()).thenReturn(3);
        int actualKittens = lion.getKittens();
        assertEquals(3, actualKittens);
        Mockito.verify(feline).getKittens();
    }

    @Test
    void shouldReturnCorrectFoodList() throws Exception {
        Lion lion = new Lion(feline, "Самка");
        List<String> expectedFood = List.of("Животные", "Птицы");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expectedFood);
        List<String> actualFood = lion.getFood();
        assertEquals(expectedFood, actualFood);
        Mockito.verify(feline).getFood("Хищник");
    }
}
