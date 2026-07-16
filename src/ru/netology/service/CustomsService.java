package ru.netology.service;

public class CustomsService {

        public static int calculateCustoms(int price, int weight) {
            int duty = (price / 100) + (weight * 100);
            return duty;
        }
}
