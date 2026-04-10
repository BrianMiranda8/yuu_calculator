package com.example;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static boolean isNumber(String string){
        try{
            Float.parseFloat(string);
            return true;
        } catch (NumberFormatException  e) {
            return  false;
        }
    }
    public static void main(){

        boolean loopFlag = true;
        Scanner scanner = new Scanner(System.in);
        String[] validOperations = {""};
        IO.println("Enter your digit followed by your operator when you want to get the answer enter =");

        Stack<String> operationHistory = new Stack<>();

        while(loopFlag){

            if( !operationHistory.isEmpty() && isNumber(operationHistory.lastElement()) ){
                IO.print("Enter Operation: ");
            }else{
                IO.print("Enter Digit: ");

            }
            // TODO: CHECK USER INPUT
            String userInput = scanner.nextLine();




            operationHistory.push(userInput);

            if(userInput.contains("=")){

                int sum = 0;
                String operation = null;

                for (int element = 0; element < operationHistory.size(); element++){

                    String currentElement = operationHistory.get(element);

                    if ( element == 0){

                        sum += Float.parseFloat(currentElement);
                        continue;

                    }
                    if (isNumber(currentElement )){
                        switch (operation){
                            case "+":
                                sum += Float.parseFloat(currentElement);
                                break;
                            case "-":
                                sum -= Float.parseFloat(currentElement);

                                break;
                            case "*":
                                sum *= Float.parseFloat(currentElement);

                                break;
                            case "/":
                                sum /= Float.parseFloat(currentElement);

                                break;
                            case "%":
                                sum %= Float.parseFloat(currentElement);

                                break;

                        }
                    }else{
                       operation = currentElement;
                    }
                }
                IO.println(sum);
                loopFlag = false;
            }

        }
    }
}
