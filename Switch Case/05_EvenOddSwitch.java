/*
5) Write a program to perform even and odd operation using switch.
*/

import java.util.Scanner;

class EvenOddSwitch{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number:");
        int n = sc.nextInt();

        switch(n % 2){
            case 0: System.out.println("Even"); break;
            case 1: System.out.println("Odd"); break;
        }
    }
}
