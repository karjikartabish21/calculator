import java.util.Scanner;

public class Main {
    public static void main( String [] args) {
while (true) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number:");
    int a = sc.nextInt();
    System.out.println("Enter second number:");
    int b = sc.nextInt();
    int result = 0;
    System.out.println("enter the operator:");
    char ch = sc.next().trim().charAt(0);
    if (ch == '+') {
        result = a + b;
        System.out.println("result is :" + result);

    } else if (ch == '-') {

        result = a - b;


        System.out.println("result is:" + result);
    } else if (ch == '*') {
        result = a * b;
        System.out.println("result is:" + result);
    } else if (ch == '/') {
        if (b != 0) {

            result = a / b;
            System.out.println("result is:" + result);
        } else {
            System.out.println("zero division error");
        }

}else if (ch == '%') {
        result = a % b;
        System.out.println("result is:" + result);
    } else if (ch == 'x' || ch == 'X') {
        break;
    } else {
        System.out.println("invalid operator");
    }

}

    }
}