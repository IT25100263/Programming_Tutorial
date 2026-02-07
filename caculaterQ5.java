import java.util.Scanner;

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int square(int a) {
        return a * a;
    }
}

public class IT25100263Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter the 1 num: ");
        int num1 = sc.nextInt();

        System.out.print("Enter the 2 num: ");
        int num2 = sc.nextInt();

        int sum = calc.add(num1, num2);
        int product = calc.multiply(num1, num2);
        int squareOfFirst = calc.square(num1);

        System.out.println("sum : " + sum);
        System.out.println("product: " + product);
        System.out.println("square: " + squareOfFirst);

    }
}