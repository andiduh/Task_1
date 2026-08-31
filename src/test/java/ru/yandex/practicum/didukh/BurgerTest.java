package ru.yandex.practicum.didukh;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static praktikum.IngredientType.SAUCE;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredient;

    @Mock
    private Ingredient anotherIngredient;

    @BeforeEach
    void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunShouldSetBun() {
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    public void addIngredientShouldAddIngredientToTheList() {
        burger.addIngredient(ingredient);
        assertTrue(burger.ingredients.contains(ingredient));
    }

    @Test
    public void removeIngredientShouldRemoveIngredientFromTheList() {
        burger.addIngredient(ingredient);
        burger.removeIngredient(0);
        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientShouldChangeIndexOfIngredient() {
        burger.addIngredient(ingredient);
        burger.addIngredient(anotherIngredient);
        burger.moveIngredient(1, 0);
        assertEquals(ingredient, burger.ingredients.get(1));
        assertEquals(anotherIngredient, burger.ingredients.get(0));
    }

    @Test
    public void getPriceReturnsPrice() {
        when(bun.getPrice()).thenReturn(100.0F);
        when(ingredient.getPrice()).thenReturn(200F);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);
        burger.addIngredient(anotherIngredient);

        float expectedPrice = 400;
        assertEquals(expectedPrice, burger.getPrice());
    }

    @Test
    public void getReceiptReturnsReceipt() {
        when(bun.getName()).thenReturn("red bun");
        when(bun.getPrice()).thenReturn(100.0F);
        when(ingredient.getName()).thenReturn("sour cream");
        when(ingredient.getPrice()).thenReturn(200.0F);
        when(ingredient.getType()).thenReturn(SAUCE);

        burger.setBuns(bun);
        burger.addIngredient(ingredient);

        String expectedReceipt = String.format("(==== red bun ====)%n" +
                "= sauce sour cream =%n" +
                "(==== red bun ====)%n%n" +
                "Price: 400,000000%n");

        assertEquals(expectedReceipt, burger.getReceipt());
    }
}
