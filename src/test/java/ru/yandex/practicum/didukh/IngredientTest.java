package ru.yandex.practicum.didukh;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Ingredient;
import praktikum.IngredientType;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static praktikum.IngredientType.FILLING;
import static praktikum.IngredientType.SAUCE;

public class IngredientTest {

    private static Stream<Arguments> ingredientDataProvider() {
        return Stream.of(
                Arguments.of(SAUCE, "hot sauce", 100),
                Arguments.of(SAUCE, "sour cream", 200),
                Arguments.of(SAUCE, "chili sauce", 300),
                Arguments.of(FILLING, "cutlet", 100),
                Arguments.of(FILLING, "dinosaur", 200),
                Arguments.of(FILLING, "sausage", 300)
        );
    }

    @ParameterizedTest
    @MethodSource("ingredientDataProvider")
    public void getPriceOfIngredientReturnsPrice(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);
        float actualPrice = ingredient.getPrice();
        assertEquals(price, actualPrice);
    }

    @ParameterizedTest
    @MethodSource("ingredientDataProvider")
    public void getNameOfIngredientReturnsPrice(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);
        String actualName = ingredient.getName();
        assertEquals(name, actualName);
    }

    @ParameterizedTest
    @MethodSource("ingredientDataProvider")
    public void getTypeOfIngredientReturnsPrice(IngredientType type, String name, float price) {
        Ingredient ingredient = new Ingredient(type, name, price);
        IngredientType actualType = ingredient.getType();
        assertEquals(type, actualType);
    }
}
