package ru.yandex.practicum.didukh;

import org.junit.jupiter.api.Test;
import praktikum.IngredientType;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTypeTest {

    @Test
    public void thereAreTwoTypeOfIngredients() {
        assertEquals(IngredientType.SAUCE, IngredientType.valueOf("SAUCE"));
        assertEquals(IngredientType.FILLING, IngredientType.valueOf("FILLING"));
    }
}
