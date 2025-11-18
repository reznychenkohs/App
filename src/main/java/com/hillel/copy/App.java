package com.hillel.copy;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number:");
        int a = scanner.nextInt();
        System.out.print("Enter operator: ");
        String operator = scanner.next();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        org.hillel.App.calculate(a, b, operator);

    }
}
