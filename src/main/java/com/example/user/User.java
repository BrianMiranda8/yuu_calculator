package com.example.user;

import java.util.ArrayList;
import java.util.Stack;

import static com.example.math.Math.isNumber;

public class User {
    public static boolean validateInput(Stack<String> inputHistory, String userInput, ArrayList<String> operations){
        if(!inputHistory.isEmpty() && isNumber(userInput) && isNumber(inputHistory.lastElement())){
            return  false;
        }
        if (!isNumber(userInput) && !operations.contains(userInput)) {
            return false;
        }
        // this is gross
        if (!inputHistory.isEmpty() && operations.contains(inputHistory.lastElement()) && operations.contains(userInput)) {
            return false;
        }

        return true;
    }
}
