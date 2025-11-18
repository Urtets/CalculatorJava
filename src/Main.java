import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] theLine = sc.nextLine().split(" ");
        double a = 0, b = 0;
        boolean ifRight = true;
        try {
            a = Double.parseDouble(theLine[0]);
            b = Double.parseDouble(theLine[2]);
        } catch (NumberFormatException e) {
            System.out.println("Error! Not number");
            ifRight = false;
            return;
        }

        if ("+-/*".contains(theLine[1]) && ifRight) {
            switch (theLine[1]) {
                case "+": {
                    System.out.println(a + b);
                    break;
                }
                case "-": {
                    System.out.println(a - b);
                    break;
                }
                case "/": {
                    try {
                        if (b == 0.0)
                            System.out.println("Error! Division by zero");
                        else
                            System.out.println(a / b);

                    } catch (ArithmeticException e) {
                        System.out.println("Error! Division by zero");
                    }
                    break;
                }
                case "*": {
                    System.out.println(a * b);
                    break;
                }
            }
        } else {
            System.out.println("Operation Error!");
        }

    }


    public String readFileHere(String filename) {
        String firstLine = "";
        try (FileReader reader = new FileReader("input.txt"); Scanner sc = new Scanner(reader)) {
            firstLine = sc.nextLine();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return firstLine;
    }
}