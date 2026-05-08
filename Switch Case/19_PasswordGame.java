/*
19) Password Game
*/

import java.util.Scanner;

class PasswordGame{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Password Game");

      int password = sc.nextInt();

switch (password) {
    case 1234:
        System.out.println("Access Granted");
        break;
    default:
        System.out.println("Access Denied");
}

    }
}
