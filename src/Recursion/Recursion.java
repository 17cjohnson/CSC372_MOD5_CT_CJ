package Recursion;

import java.util.Scanner;

public class Recursion {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Please enter 5 numbers below, this program will multiply them and give you the final product.");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = keyboard.nextInt();
        }

        int answer = product(numbers, 0);

        System.out.println("\nAnswer is below:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println("\nThe Final Product is = " + answer);

        keyboard.close();
    }

    public static int product(int[] numbers, int index) {
        if (index == numbers.length - 1) {
            return numbers[index];
        }

        return numbers[index] * product(numbers, index + 1);
    }
}
