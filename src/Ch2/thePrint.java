package Ch2;

import java.util.Scanner;

public class thePrint {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //2.Receives an input and checks for its value and prints it back.
        System.out.println("Enter a Number: ");
        int a = scanner.nextInt();
        System.out.println(a);
        /*3.Receives two inputs a number and a string and prints the
        string on different lines according to the given number*/
        System.out.println("Enter the Number: ");
        int num = scanner.nextInt();
        System.out.println("Enter the String: ");
        String str = scanner.next();
        for (int i = 0; i < num; i++) {
            System.out.println(str);
        }
    }
}
