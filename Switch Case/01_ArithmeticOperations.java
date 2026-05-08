/*
1) Perform operation
1) Addition
2) Subtraction
3) Multiplication
4) Division
5) Modulus
*/

import java.util.Scanner;

class ArithmeticOperations{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        System.out.println("Enter choice:");
        int choice = sc.nextInt();

        switch(choice){
            case 1: System.out.println("Addition = " + (a+b)); break;
            case 2: System.out.println("Subtraction = " + (a-b)); break;
            case 3: System.out.println("Multiplication = " + (a*b)); break;
            case 4: System.out.println("Division = " + (a/b)); break;
            case 5: System.out.println("Modulus = " + (a%b)); break;
            default: System.out.println("Invalid");
        }
    }
}
