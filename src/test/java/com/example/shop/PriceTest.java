package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PriceTest {

    @Test
    @DisplayName("10% 할인")
    void discount10() {
        assertEquals(9000, Price.discountPrice(10000, 0.1));
    }

    @Test
    @DisplayName("음수 가격은 오류")
    void negativePrice() {
        assertThrows(IllegalArgumentException.class, () -> Price.discountPrice(-1, 0.1));
    }

    @Test
    @DisplayName("할인율 범위 밖은 오류")
    void rateOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> Price.discountPrice(1000, 1.5));
    }

    @Test
    @DisplayName("회원 등급별 할인율")
    void memberRate() {
        assertEquals(0.1, Price.memberRate("GOLD"));
        assertEquals(0.05, Price.memberRate("SILVER"));
        assertEquals(0, Price.memberRate("BRONZE"));
    }

    @Test
    @DisplayName("PLATINUM 할인율")
    void platinum() {
        assertEquals(0.15, Price.memberRate("PLATINUM"));
    }
}