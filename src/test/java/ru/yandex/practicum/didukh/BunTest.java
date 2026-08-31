package ru.yandex.practicum.didukh;

import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import praktikum.Bun;
import org.junit.jupiter.params.ParameterizedTest;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    private static Stream<Arguments> bunDataProvider() {
        return Stream.of(
                Arguments.of("black bun", 100),
                Arguments.of("white bun", 200),
                Arguments.of("red bun", 300)
        );
    }

    @ParameterizedTest
    @MethodSource("bunDataProvider")
    public void getNameReturnsName(String name, float price) {
        Bun bun = new Bun(name, price);
        String actualName = bun.getName();
        assertEquals(name, actualName);
    }

    @ParameterizedTest
    @MethodSource("bunDataProvider")
    public void getPriceReturnsPrice(String name, float price) {
        Bun bun = new Bun(name, price);
        float actualPrice = bun.getPrice();
        assertEquals(price, actualPrice);
    }
}
