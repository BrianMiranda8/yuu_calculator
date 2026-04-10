package com.example;

import com.example.user.User;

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
            boolean isUserInputValid = User.validateInput(inputHistory,userInput,operations);

            // check user inputs
            if(!isUserInputValid){
                IO.println("Invalid Operations");
                continue;
            }


            inputHistory.push(userInput);

            for (String el : inputHistory) {
                IO.print(el + " ");
            }
            IO.println();



            if (userInput.contains("=")) {

                double total = getTotal(inputHistory);
                IO.println(total);
                IO.println("Operation Complete");
                inputHistory.clear();
                IO.println();
                IO.println();

            }

        }
    }

    private static double getTotal(Stack<String> inputHistory) {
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
        return total;
    }
}
