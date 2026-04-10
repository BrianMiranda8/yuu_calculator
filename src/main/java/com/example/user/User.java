package com.example.user;

import java.util.ArrayList;
import java.util.Stack;

import static com.example.math.Math.isNumber;

public class User {
    public static boolean validInput(Stack<String> inputHistory, String userInput, ArrayList<String> operations){
        if (!isNumber(userInput) && !operations.contains(userInput)) {
            IO.println("Invalid Operation ");
            return false;
        }
        // this is gross
        if (!inputHistory.isEmpty() && operations.contains(inputHistory.lastElement()) && operations.contains(userInput)) {
            IO.println("Invalid Operation ");
            return false;
        }

        return true;
    }
}
