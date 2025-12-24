/* Intro to Data Structures : Program #2
 * A program to show use of a custom made data array, and a method to perform operations on it
*/

import java.util.ArrayList;
import java.util.Scanner;

class Stack<E> {
    private ArrayList<E> stack = new ArrayList<>();
    private int top = 0;

    // Add a New Element to the Top of the Stack
    public void Push(E value) {
        stack.add(value);
        this.top++;
    }

    // Remove and Return Element that's at top of Stack
    public E Pop() {
        E Object = null;
        if (isEmpty()) {
            return Object;
        }
        else {
            Object = stack.get(this.top - 1);
            stack.remove(this.top - 1);
            this.top--;
            return Object;
        }
    }

    // Return Element that's at Top of Stack
    public E Peek() {
        E Object = null;
        if (isEmpty()) {
            return Object;
        }
        else {
            Object = stack.get(this.top - 1);
            return Object;
        }
    }

    // Return the Length of the Stack
    public int Length() {
        return this.top;
    }

    // Return T/F for Stack is Empty
    public boolean isEmpty() {
        return this.top == 0;
    }

    // Invert the Stack
    public void invert() {
        ArrayList<E> temp = new ArrayList<>();
        for (int i = stack.size() - 1; i >= 0; i--) {
            temp.add(stack.get(i));
        }
        stack = temp;
    }
}

public class RPN_Calculator {
    // Check to see if a String is a Numeric/Double
    public static boolean isDouble(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } 
        catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Create 2 Stacks (Operators and Numbers)
        Stack<String> operators = new Stack<>();
        Stack<Double> numbers = new Stack<>();

        // Used to Break up Equation into Sections
        ArrayList<String> extendedInputs = new ArrayList<>();

        // Main Menu Input Loop
        while(true) {
            String[] inputs;
            double answer = 0;
            boolean printAnswer = true;
            boolean invalidInput = false;

            // If Equation is long, Break it up into Sections, Ex: (1 2 3 + *) (4 +)  
            boolean extraNumbers = false;
            boolean extraOperators = false;

            // The Equation is Finished, Ask for a New Input
            if (extendedInputs.isEmpty()) {
                System.out.print("\nRPN Calculator: ");
                String expression = input.nextLine();
                inputs = expression.split(" ");
            }

            // There are more Sections of the Equation that need to be Computed
            else {
                inputs = new String[extendedInputs.size()];
                for (int i = 0; i < extendedInputs.size(); i++) {
                    inputs[i] = extendedInputs.get(i);
                }
                extendedInputs.clear();
            }

            // Determine if each part of input is a Number, Operater, or is Invalid
            for (String character : inputs) {
                
                // Push Numbers to numbers Stack
                if (isDouble(character)) {
                    if (extraNumbers) {
                        extraOperators = true;
                        extendedInputs.add(character); // Add to List to be Computed Later
                    }
                    else {
                        numbers.Push(Double.parseDouble(character)); // Add to List to Stack
                    }
                }

                // Push Operators to operators Stack
                else if (character.equals("+") || character.equals("-") || character.equals("*") || character.equals("/") || character.equals("%")) {
                    if (extraOperators) {
                        extendedInputs.add(character); // Add to List to be Computed Later
                    }
                    else {
                        operators.Push(character); // Add to List to Stack
                        extraNumbers = true;
                    }
                }

                // Skip over Empty Space
                else if (character == null) {;}

                // Invalid Input(s) Error
                else {
                    if (!invalidInput) {
                        System.out.println("\nError: Invalid Input Ignored");
                        invalidInput = true;
                    }
                }
            }
            
            // Invert the operators Stack to work properly
            operators.invert();

            // Check to make sure there are atleast two Numbers in the Stack
            if (numbers.Length() < 2) {
                System.out.println("\nError: Insufficient Numbers");
            }

            else {
                // Perform Calculations until the Stacks are Empty
                while (!numbers.isEmpty() || !operators.isEmpty()) {

                    // Insufficient Operands
                    if (operators.isEmpty()) {
                        System.out.println("\nError: Insufficient Operands");
                        printAnswer = false;
                        break;
                    }
                    // Insufficient Numbers
                    if (numbers.isEmpty()) {
                        System.out.println("\nError: Insufficient Numbers");
                        printAnswer = false;
                        break;
                    }

                    double num2 = numbers.Pop();
                    double num1 = numbers.Pop();
                    String operator = operators.Pop();

                    // Addition
                    if (operator.equals("+")) {
                        answer += num1 + num2;
                    }
                    // Subtraction
                    if (operator.equals("-")) {
                        answer += num1 - num2;
                    }
                    // Multiplication
                    if (operator.equals("*")) {
                        answer += num1 * num2;
                    }
                    // Division
                    if (operator.equals("/")) {
                        if (num2 == 0) {
                            System.out.println("\nError: Division By Zero");
                            printAnswer = false;
                            break;
                        }
                        answer += (double)(num1 / num2);
                    }
                    // Modulus
                    if (operator.equals("%")) {
                        answer += num1 % num2;
                    }

                    // Push Answer back onto Stack
                    if (!operators.isEmpty()) {
                        numbers.Push(answer);
                        answer = 0;
                    }
                }

                // Print Final Answer or Continue with Remaining Parts of Equation
                if (printAnswer) {
                    if (!extendedInputs.isEmpty()) {
                        extendedInputs.add(0, String.valueOf(answer)); 
                    }
                    else {
                        System.out.println("\n" + answer);
                    }
                }
            }
        }
    }
}