package com.example;

import com.example.PasswordGenerator;

public class PasswordApp {

    public static void main(String[] args) {
        String password = PasswordGenerator.generatePassword(12);

        System.out.println("Згенерований пароль: " + password);
        System.out.println("Довжина пароля: " + password.length());

        if (password.length() == 12) {
            System.out.println("Перевірка пройдена: довжина правильна.");
        } else {
            System.out.println("Помилка: довжина неправильна.");
        }
    }
}