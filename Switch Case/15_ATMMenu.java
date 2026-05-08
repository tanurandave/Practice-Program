/*
15) ATM menu options
*/

import java.util.Scanner;

class ATMMenu{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: ATM menu options");

        int choice = sc.nextInt();

switch (choice) {
    case 1: System.out.println("Balance"); break;
    case 2: System.out.println("Withdraw"); break;
    case 3: System.out.println("Deposit"); break;
    case 4: System.out.println("Mini Statement"); break;
    default: System.out.println("Invalid");
}

    }
}
