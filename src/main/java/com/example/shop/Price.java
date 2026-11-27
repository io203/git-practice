package com.example.shop;

public final class Price {

    private Price() {
    }

    // 할인 가격 계산- test
    public static long discountPrice(long price, double rate) {
        if (price < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
        if (rate < 0 || rate > 1) {
            throw new IllegalArgumentException("rate must be between 0 and 1");
        }
        return Math.round(price * (1 - rate));
    }

    // 회원 등급별 할인율
    public static double memberRate(String grade) {
        switch (grade) {
            case "PLATINUM":
                return 0.15;
            case "GOLD":
                return 0.1;
            case "SILVER":
                return 0.05;
            default:
                return 0;
        }
    }
}