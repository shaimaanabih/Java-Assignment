package javaAssignment;

import java.util.Scanner;

public class NumberAnalyzer {


    /**
     * NumberAnalyzer - A console application that performs various number operations.
     * It uses a menu-driven interface with loops, conditions, and methods.
     */

        /**
         * Prints numbers from 10 down to 1, each on a new line.
         * Uses a for loop that counts downward.
         */
        public static void printNumbersDescending() {
            for (int i = 10; i >= 1; i--) {
                System.out.println(i);
            }
        }

        /**
         * Prints numbers from 1 to 10 and labels each as Even or Odd.
         * Uses the modulus operator to determine whether a number is divisible by 2.
         */
        public static void printEvenOrOdd() {
            for (int i = 1; i <= 10; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " -> Even");
                } else {
                    System.out.println(i + " -> Odd");
                }
            }
        }

        /**
         * Determines whether a given number is positive, negative, or zero.
         *
         * @param number The integer value entered by the user to be checked.
         * @return A String saying "Positive", "Negative", or "Zero" based on the value.
         */
        public static String checkNumberType(int number) {
            if (number > 0) {
                return "Positive";
            } else if (number < 0) {
                return "Negative";
            } else {
                return "Zero";
            }
        }

        /**
         * Calculates and returns the sum of two integer values.
         *
         * @param number1 The first integer provided by the user.
         * @param number2 The second integer provided by the user.
         * @return The total sum of number1 and number2.
         */
        public static int calculateSum(int number1, int number2) {
            return number1 + number2;
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int choice;

            do {
                // Display menu
                System.out.println("=========================");
                System.out.println("  Number Analyzer Menu");
                System.out.println("=========================");
                System.out.println("1 - Print Numbers 10 to 1");
                System.out.println("2 - Print Even/Odd Report");
                System.out.println("3 - Check Number Type");
                System.out.println("4 - Calculate Sum Between Two Numbers");
                System.out.println("5 - Exit");
                System.out.println("=========================");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        printNumbersDescending();
                        break;

                    case 2:
                        printEvenOrOdd();
                        break;

                    case 3:
                        System.out.print("Enter a number: ");
                        int num = scanner.nextInt();
                        System.out.println(checkNumberType(num));
                        break;

                    case 4:
                        System.out.print("Enter first number: ");
                        int number1 = scanner.nextInt();
                        System.out.print("Enter second number: ");
                        int number2 = scanner.nextInt();
                        System.out.println("Sum = " + calculateSum(number1, number2));
                        break;

                    case 5:
                        System.out.println("Thank you for using Number Analyzer.");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 5);

            scanner.close();
        }
    }
