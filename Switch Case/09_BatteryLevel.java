/*
9) Battery Level
*/

import java.util.Scanner;

class BatteryLevel{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Demo Program: Battery Level");

        int choice = sc.nextInt();

       switch(choice / 25) {
    case 0: System.out.println("Low"); break;
    case 1: System.out.println("Medium"); break;
    case 2: System.out.println("High"); break;
    case 3: System.out.println("Full"); break;
}

    }
}
