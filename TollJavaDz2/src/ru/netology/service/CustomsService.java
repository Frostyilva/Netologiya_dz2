package ru.netology.service;


public class CustomsService {
    public static final int TAX = 100;

    public static int calculation(int cost, int weight) {
        int finalTax = (cost / TAX) + (weight * TAX);
        return (finalTax);
    }
}
