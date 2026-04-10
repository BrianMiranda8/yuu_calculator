package com.example;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static boolean isNumber(String string) {
        try {
            Float.parseFloat(string);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main() {


        Scanner scanner = new Scanner(System.in);
        ArrayList<String> operations = new ArrayList<>(List.of("-", "+", "/", "*", "="));
        Stack<String> inputHistory = new Stack<>();

        IO.println("Enter your digit followed by your operator when you want to get the answer enter =");

        while (true) {

            if (!inputHistory.isEmpty() && isNumber(inputHistory.lastElement())) {
                IO.print("Enter Operation: ");
            } else {
                IO.print("Enter Digit: ");
            }

            String userInput = scanner.nextLine();

// check user inputs

            // ensure that user is entering valid digits or operations
            if (!isNumber(userInput) && !operations.contains(userInput)) {
                IO.println("Invalid Operation ");
                continue;
            }
            // this is gross
            if (!inputHistory.isEmpty() && operations.contains(inputHistory.lastElement()) && operations.contains(userInput)) {
                IO.println("Invalid Operation ");
                continue;
            }

            inputHistory.push(userInput);

            for (String el : inputHistory) {
                IO.print(el + " ");
            }

            IO.println();


            // Add up history
            if (userInput.contains("=")) {

                double total = 0;

                String currentOperation = "";

                for (int element = 0; element < inputHistory.size(); element++) {

                    String currentElement = inputHistory.get(element);

                    if (element == 0) {

                        total = Float.parseFloat(currentElement);
                        continue;

                    }

                    //
                    if (isNumber(currentElement)) {
                        switch (currentOperation) {
                            case "+":
                                total += Float.parseFloat(currentElement);
                                break;
                            case "-":
                                total -= Float.parseFloat(currentElement);
                                break;
                            case "*":
                                total *= Float.parseFloat(currentElement);
                                break;
                            case "/":
                                total /= Float.parseFloat(currentElement);
                                break;
                            case "%":
                                total %= Float.parseFloat(currentElement);
                                break;

                        }
                    } else {
                        currentOperation = currentElement;
                    }
                }
                IO.println(total);
                IO.println("Operation Complete");
                inputHistory.clear();
                IO.println();
                IO.println();

            }

        }
    }
}
